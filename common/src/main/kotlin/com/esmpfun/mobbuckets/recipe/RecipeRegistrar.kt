package com.esmpfun.mobbuckets.recipe

import com.esmpfun.mobbuckets.MobBucketsPlugin
import com.esmpfun.mobbuckets.adapter.Brew
import com.esmpfun.mobbuckets.config.Tier
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.NamespacedKey
import org.bukkit.entity.Player
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.RecipeChoice
import org.bukkit.inventory.ShapelessRecipe
import org.bukkit.inventory.recipe.CraftingBookCategory

/**
 * Adds a crafting recipe and a brew for every mob bucket, and removes them again on reload.
 * Sending the recipe book reloads every online player's advancements, so recipes go in as one
 * batch, and a reload that leaves the ingredients alone keeps them; the crafted bucket gets its
 * current text from [onPrepare] instead.
 */
class RecipeRegistrar(private val plugin: MobBucketsPlugin) : org.bukkit.event.Listener {

    private val craftKeys = mutableListOf<NamespacedKey>()
    private val brewKeys = mutableListOf<NamespacedKey>()
    /** The ingredients the current recipes were made from. */
    private var registered: String? = null

    private fun ingredients(): String {
        val s = plugin.settings
        fun base(b: com.esmpfun.mobbuckets.config.RecipeBase?) =
            b?.let { r -> r.extras.joinToString { (c, n) -> "${c.choice}x$n" } + "+${r.mobItemAmount}" }
        return "${base(s.normalRecipe)}|${base(s.dangerousRecipe)}|" +
            plugin.catalog.entries.values.sortedBy { it.id }.joinToString { "${it.id}:${it.tier}:${it.mobItem.choice}" }
    }

    fun registerAll() {
        val wanted = ingredients()
        if (wanted == registered && craftKeys.isNotEmpty()) {
            registerBrewing()
            Bukkit.getOnlinePlayers().forEach { showTo(it) }
            return
        }
        unregisterAll()
        registered = wanted
        val settings = plugin.settings

        val recipes = mutableListOf<ShapelessRecipe>()
        for (entry in plugin.catalog.entries.values) {
            val base = when (entry.tier) {
                Tier.NORMAL -> settings.normalRecipe
                Tier.DANGEROUS -> settings.dangerousRecipe
            } ?: continue

            val recipe = ShapelessRecipe(NamespacedKey(plugin, "bucket_${entry.id}"), plugin.items.empty(entry, strengthened = false))
            // Exact match, so a mob bucket can't stand in for the plain bucket.
            recipe.addIngredient(RecipeChoice.ExactChoice(ItemStack(Material.BUCKET)))
            for ((item, amount) in base.extras) repeat(amount) { recipe.addIngredient(item.choice.clone()) }
            repeat(base.mobItemAmount) { recipe.addIngredient(entry.mobItem.choice.clone()) }
            recipe.group = "mobbuckets"
            recipe.category = CraftingBookCategory.MISC
            recipes += recipe
        }
        craftKeys += plugin.adapter.addRecipes(recipes)
        recipes.filter { it.key !in craftKeys }.forEach {
            plugin.logger.warning("Couldn't add the recipe for the ${it.key.key.removePrefix("bucket_")} bucket; another recipe already uses that name.")
        }
        registerBrewing()

        Bukkit.getOnlinePlayers().forEach { showTo(it) }
    }

    /** Brews carry the strengthened bucket's text, so they are always made fresh. */
    private fun registerBrewing() {
        val brews = mutableListOf<Brew>()
        val settings = plugin.settings
        settings.strengthenItem?.let { strengthenItem ->
            for (entry in plugin.catalog.entries.values) {
                if (entry.tier == Tier.NORMAL && settings.normalRecipe == null) continue
                if (entry.tier == Tier.DANGEROUS && settings.dangerousRecipe == null) continue
                brews += Brew(
                    NamespacedKey(plugin, "strengthen_${entry.id}"),
                    plugin.items.empty(entry, strengthened = true),
                    { plugin.items.isFreshEmpty(it, entry.id) },
                    plugin.items.empty(entry, strengthened = false),
                    strengthenItem,
                )
            }
        }
        plugin.adapter.replaceBrewing(brewKeys, brews)
        brewKeys.clear()
        brewKeys += brews.map { it.key }
    }

    /** A crafted bucket shows today's chances and text, even when its recipe was made before a reload. */
    @org.bukkit.event.EventHandler
    fun onPrepare(event: org.bukkit.event.inventory.PrepareItemCraftEvent) {
        val key = (event.recipe as? org.bukkit.Keyed)?.key ?: return
        if (key.namespace != NamespacedKey(plugin, "x").namespace || !key.key.startsWith("bucket_")) return
        val entry = plugin.catalog.entries[key.key.removePrefix("bucket_")] ?: return
        if (event.inventory.result != null) event.inventory.result = plugin.items.empty(entry, strengthened = false)
    }

    /** The game's own /reload throws away every recipe a plugin added. */
    @org.bukkit.event.EventHandler
    fun onDataReload(event: io.papermc.paper.event.server.ServerResourcesReloadedEvent) {
        registered = null
        registerAll()
    }

    fun unregisterAll() {
        if (craftKeys.isEmpty() && brewKeys.isEmpty()) return
        plugin.adapter.removeRecipes(craftKeys)
        plugin.adapter.replaceBrewing(brewKeys, emptyList())
        craftKeys.clear()
        brewKeys.clear()
        registered = null
    }

    fun showTo(player: Player) {
        if (plugin.settings.showInRecipeBook && craftKeys.isNotEmpty()) player.discoverRecipes(craftKeys)
    }
}

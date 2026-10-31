package com.esmpfun.mobbuckets.recipe

import com.esmpfun.mobbuckets.MobBucketsPlugin
import com.esmpfun.mobbuckets.config.Tier
import io.papermc.paper.potion.PotionMix
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.NamespacedKey
import org.bukkit.entity.Player
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.RecipeChoice
import org.bukkit.inventory.ShapelessRecipe
import org.bukkit.inventory.recipe.CraftingBookCategory

// Paper 26.2 deprecated these calls in favour of BrewingRecipe and batch adds, which 1.21 doesn't have.
/**
 * Adds a crafting recipe and a brewing mix for every mob bucket, and removes them again on reload.
 * Each recipe added makes the server reload every online player's advancements, so a reload that
 * leaves the ingredients alone keeps the recipes; the crafted bucket gets its current text from
 * [onPrepare] instead.
 */
@Suppress("DEPRECATION")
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

        for (entry in plugin.catalog.entries.values) {
            val base = when (entry.tier) {
                Tier.NORMAL -> settings.normalRecipe
                Tier.DANGEROUS -> settings.dangerousRecipe
            } ?: continue

            val key = NamespacedKey(plugin, "bucket_${entry.id}")
            val recipe = ShapelessRecipe(key, plugin.items.empty(entry, strengthened = false))
            // Exact match, so a mob bucket can't stand in for the plain bucket.
            recipe.addIngredient(RecipeChoice.ExactChoice(ItemStack(Material.BUCKET)))
            for ((item, amount) in base.extras) repeat(amount) { recipe.addIngredient(item.choice.clone()) }
            repeat(base.mobItemAmount) { recipe.addIngredient(entry.mobItem.choice.clone()) }
            recipe.group = "mobbuckets"
            recipe.category = CraftingBookCategory.MISC
            if (Bukkit.addRecipe(recipe, false)) {
                craftKeys += key
            } else {
                plugin.logger.warning("Couldn't add the recipe for the ${entry.id} bucket; another recipe already uses that name.")
            }

        }
        registerBrewing()

        Bukkit.updateRecipes()
        Bukkit.getOnlinePlayers().forEach { showTo(it) }
    }

    /** Brewing mixes carry the strengthened bucket's text, so they are always made fresh; that is cheap. */
    private fun registerBrewing() {
        val brewer = Bukkit.getPotionBrewer()
        brewKeys.forEach { brewer.removePotionMix(it) }
        brewKeys.clear()
        val strengthenItem = plugin.settings.strengthenItem ?: return
        for (entry in plugin.catalog.entries.values) {
            if (entry.tier == Tier.NORMAL && plugin.settings.normalRecipe == null) continue
            if (entry.tier == Tier.DANGEROUS && plugin.settings.dangerousRecipe == null) continue
            val brewKey = NamespacedKey(plugin, "strengthen_${entry.id}")
            brewer.addPotionMix(
                PotionMix(
                    brewKey,
                    plugin.items.empty(entry, strengthened = true),
                    PotionMix.createPredicateChoice { plugin.items.isFreshEmpty(it, entry.id) },
                    RecipeChoice.MaterialChoice(strengthenItem),
                )
            )
            brewKeys += brewKey
        }
    }

    /** A crafted bucket shows today's chances and text, even when its recipe was made before a reload. */
    @org.bukkit.event.EventHandler
    fun onPrepare(event: org.bukkit.event.inventory.PrepareItemCraftEvent) {
        val key = (event.recipe as? org.bukkit.Keyed)?.key ?: return
        if (key.namespace != NamespacedKey(plugin, "x").namespace || !key.key.startsWith("bucket_")) return
        val entry = plugin.catalog.entries[key.key.removePrefix("bucket_")] ?: return
        if (event.inventory.result != null) event.inventory.result = plugin.items.empty(entry, strengthened = false)
    }

    fun unregisterAll() {
        if (craftKeys.isEmpty() && brewKeys.isEmpty()) return
        craftKeys.forEach { Bukkit.removeRecipe(it, false) }
        brewKeys.forEach { Bukkit.getPotionBrewer().removePotionMix(it) }
        craftKeys.clear()
        brewKeys.clear()
        registered = null
        Bukkit.updateRecipes()
    }

    fun showTo(player: Player) {
        if (plugin.settings.showInRecipeBook && craftKeys.isNotEmpty()) player.discoverRecipes(craftKeys)
    }
}

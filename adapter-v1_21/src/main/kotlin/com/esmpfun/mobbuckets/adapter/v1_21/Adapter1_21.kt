package com.esmpfun.mobbuckets.adapter.v1_21

import com.esmpfun.mobbuckets.adapter.Brew
import com.esmpfun.mobbuckets.adapter.ServerAdapter
import io.papermc.paper.potion.PotionMix
import org.bukkit.Bukkit
import org.bukkit.Keyed
import org.bukkit.NamespacedKey
import org.bukkit.inventory.Recipe
import org.bukkit.inventory.RecipeChoice
import org.bukkit.inventory.meta.ItemMeta
import java.lang.reflect.Method

/** Minecraft 1.21 to 26.2: brewing goes through potion mixes, recipe adds can skip the resend. */
@Suppress("DEPRECATION")
class Adapter1_21 : ServerAdapter {

    override val versions = "1.21 to 26.2"

    // ItemMeta.setItemModel only exists from 1.21.4.
    private val setItemModel: Method? =
        runCatching { ItemMeta::class.java.getMethod("setItemModel", NamespacedKey::class.java) }.getOrNull()

    override fun setItemModel(meta: ItemMeta, model: NamespacedKey) {
        setItemModel?.invoke(meta, model)
    }

    override fun addRecipes(recipes: List<Recipe>): List<NamespacedKey> {
        val added = recipes.filter { Bukkit.addRecipe(it, false) }.map { (it as Keyed).key }
        if (added.isNotEmpty()) Bukkit.updateRecipes()
        return added
    }

    override fun removeRecipes(keys: Collection<NamespacedKey>) {
        if (keys.isEmpty()) return
        keys.forEach { Bukkit.removeRecipe(it, false) }
        Bukkit.updateRecipes()
    }

    override fun replaceBrewing(old: Collection<NamespacedKey>, new: List<Brew>) {
        val brewer = Bukkit.getPotionBrewer()
        old.forEach { brewer.removePotionMix(it) }
        for (brew in new) {
            brewer.addPotionMix(
                PotionMix(brew.key, brew.result, PotionMix.createPredicateChoice(brew.input), RecipeChoice.MaterialChoice(brew.ingredient))
            )
        }
    }
}

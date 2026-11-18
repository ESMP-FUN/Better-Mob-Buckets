package com.esmpfun.mobbuckets.adapter.v26_4

import com.esmpfun.mobbuckets.adapter.Brew
import com.esmpfun.mobbuckets.adapter.ServerAdapter
import org.bukkit.Bukkit
import org.bukkit.Keyed
import org.bukkit.NamespacedKey
import org.bukkit.inventory.BrewingRecipe
import org.bukkit.inventory.Recipe
import org.bukkit.inventory.RecipeChoice
import org.bukkit.inventory.meta.ItemMeta

// TODO(26.4): compiled against the Paper 26.3 API until a 26.4 API is published (see
// paper264 in build.gradle.kts). Same calls as Adapter26_3 for now; put 26.4 changes here.
/** Minecraft 26.4. */
class Adapter26_4 : ServerAdapter {

    override val versions = "26.4"

    override fun setItemModel(meta: ItemMeta, model: NamespacedKey) {
        meta.itemModel = model
    }

    override fun addRecipes(recipes: List<Recipe>): List<NamespacedKey> {
        // A batch with a key that is already taken fails as a whole, so those are left out first.
        val free = recipes.filter { Bukkit.getRecipe((it as Keyed).key) == null }
        if (free.isEmpty() || !Bukkit.addRecipes(free)) return emptyList()
        return free.map { (it as Keyed).key }
    }

    override fun removeRecipes(keys: Collection<NamespacedKey>) {
        if (keys.isNotEmpty()) Bukkit.removeRecipes(keys.toList())
    }

    override fun replaceBrewing(old: Collection<NamespacedKey>, new: List<Brew>) {
        removeRecipes(old)
        addRecipes(new.map {
            BrewingRecipe(it.key, it.result, RecipeChoice.predicateChoice(it.input, it.inputExample), RecipeChoice.MaterialChoice(it.ingredient))
        })
    }
}

package com.esmpfun.mobbuckets.adapter.v26_4

import com.esmpfun.mobbuckets.adapter.Brew
import com.esmpfun.mobbuckets.adapter.ServerAdapter
import io.papermc.paper.datacomponent.DataComponentTypes
import io.papermc.paper.datacomponent.item.TooltipDisplay
import org.bukkit.Bukkit
import org.bukkit.Keyed
import org.bukkit.NamespacedKey
import org.bukkit.inventory.BrewingRecipe
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.Recipe
import org.bukkit.inventory.RecipeChoice
import org.bukkit.inventory.meta.ItemMeta

/** Minecraft 26.4: as 26.3, plus lore lines that the client keeps as written. */
class Adapter26_4 : ServerAdapter {

    override val versions = "26.4"

    override fun setItemModel(meta: ItemMeta, model: NamespacedKey) {
        meta.itemModel = model
    }

    // The 26.4 client re-wraps tooltip lines wider than about 30 characters.
    override fun keepLoreLines(item: ItemStack) {
        val current = item.getData(DataComponentTypes.TOOLTIP_DISPLAY)
        if (current != null && !current.splitLines()) return
        val display = TooltipDisplay.tooltipDisplay().splitLines(false)
        if (current != null) display.hideTooltip(current.hideTooltip()).hiddenComponents(current.hiddenComponents())
        item.setData(DataComponentTypes.TOOLTIP_DISPLAY, display.build())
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

package com.esmpfun.mobbuckets.adapter

import org.bukkit.Material
import org.bukkit.NamespacedKey
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.Recipe
import org.bukkit.inventory.meta.ItemMeta
import java.util.function.Predicate

/** A brewing stand recipe: [input] in a bottle spot plus [ingredient] on top makes [result]. */
class Brew(
    val key: NamespacedKey,
    val result: ItemStack,
    val input: Predicate<ItemStack>,
    val inputExample: ItemStack,
    val ingredient: Material,
)

/** The calls that differ between the Minecraft versions Mob Buckets runs on. */
interface ServerAdapter {
    /** Which Minecraft versions this adapter is for, as the startup log names them. */
    val versions: String

    /** Gives the item a resource pack picture; does nothing where the server can't. */
    fun setItemModel(meta: ItemMeta, model: NamespacedKey)

    /** Stops the client re-wrapping the item's lore lines (Minecraft 26.4 wraps long ones). */
    fun keepLoreLines(item: ItemStack) {}

    /**
     * Adds crafting recipes and sends the recipe book to online players once, however many
     * there are (each send reloads every player's advancements). Returns the keys that went in.
     */
    fun addRecipes(recipes: List<Recipe>): List<NamespacedKey>

    fun removeRecipes(keys: Collection<NamespacedKey>)

    /** Removes the brews under [old] and adds [new] ones. */
    fun replaceBrewing(old: Collection<NamespacedKey>, new: List<Brew>)
}

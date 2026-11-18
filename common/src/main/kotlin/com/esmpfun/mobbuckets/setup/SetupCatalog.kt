package com.esmpfun.mobbuckets.setup

/**
 * The settings `/mobbuckets setup` walks through, in order: the two chances owners change
 * most, then the switches (all of them ship on). Every one applies straight away through
 * [SetupController]. To add a step, add it here and its `setup.steps.<id>` text in
 * messages.yml; `SetupCatalogPathsTest` checks both exist.
 */
object SetupCatalog {

    val steps: List<SetupStep> = listOf(
        SetupStep.Choice(
            "chance", "catching.chance",
            options = listOf(25, 50, 75, 100).map { ChoiceOption("$it", "setup.steps.chance.options.$it", it) },
            formatCurrent = { percent(it, DEFAULT_CHANCE) },
        ),
        SetupStep.Choice(
            "strengthened-chance", "catching.strengthened-chance",
            options = listOf(50, 75, 90, 100).map { ChoiceOption("$it", "setup.steps.strengthened-chance.options.$it", it) },
            formatCurrent = { percent(it, DEFAULT_STRENGTHENED_CHANCE) },
        ),

        SetupStep.Toggle("strengthening", "strengthening.enabled", default = true),
        SetupStep.Toggle("own-pets", "catching.only-owner-catches-pets", default = true),
        SetupStep.Toggle("other-plugins", "catching.protect-other-plugins-mobs", default = true),
        SetupStep.Toggle("spawner-mobs", "catching.spawner-mobs", default = true),
        SetupStep.Toggle("never-despawn", "releasing.mobs-never-despawn", default = true),
        SetupStep.Toggle("claims", "claims.respect-claims", default = true, requiresPlugin = "GriefPrevention"),
        SetupStep.Toggle("recipe-book", "crafting.show-in-recipe-book", default = true),
    )

    fun stepAt(index: Int): SetupStep? = steps.getOrNull(index)
    val count: Int get() = steps.size

    private const val DEFAULT_CHANCE = 50
    private const val DEFAULT_STRENGTHENED_CHANCE = 75

    private fun percent(value: Any?, default: Int): String {
        val n = (value as? Number)?.toInt() ?: return "not set"
        return if (n == default) "$n% (default)" else "$n%"
    }
}

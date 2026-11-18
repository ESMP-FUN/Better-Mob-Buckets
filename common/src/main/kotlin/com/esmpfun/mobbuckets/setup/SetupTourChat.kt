package com.esmpfun.mobbuckets.setup

import com.esmpfun.mobbuckets.messages.Messages
import org.bukkit.Bukkit
import org.bukkit.entity.Player

/**
 * The clickable-chat tour, used where Paper's Dialog API is missing. Each button is a
 * `/mobbuckets setup <action> <step>` command, so a step renders from its number alone.
 */
class SetupTourChat(
    private val messages: Messages,
    private val controller: SetupController,
) : SetupTour {

    override fun render(player: Player, index: Int) {
        val step = controller.stepAt(index) ?: run { complete(player); return }
        val sb = StringBuilder()
        sb.append("<dark_aqua><st>                    </st> <gold>Setup <gray>(${index + 1}/${controller.stepCount})</gold> <dark_aqua><st>                    </st>\n")
        sb.append("<yellow><bold>").append(title(step)).append("</bold>\n")
        desc(step).forEach { sb.append("<gray>").append(it).append("\n") }
        step.cpuImpact?.let { sb.append("<gray>CPU use: <").append(it.mini).append(">").append(it.text).append("\n") }
        sb.append("\n").append(currentLine(step)).append("\n")
        sb.append(buttons(step, index))
        player.sendRichMessage(sb.toString())
    }

    override fun complete(player: Player) {
        controller.markComplete()
        player.sendRichMessage(lines("setup.complete").joinToString("\n"))
    }

    fun intro(player: Player) {
        lines("setup.intro").forEach { player.sendRichMessage(it) }
    }

    private fun lines(key: String): List<String> =
        messages.template(key)?.trimEnd('\n')?.split('\n') ?: emptyList()

    private fun title(step: SetupStep): String = messages.template(step.titleKey) ?: step.configPath

    private fun desc(step: SetupStep): List<String> = lines(step.descKey)

    private fun currentLine(step: SetupStep): String = when (step) {
        is SetupStep.Toggle -> {
            val on = controller.isEnabled(step.configPath, step.default)
            "<gray>Currently: " + if (on) "<green>On" else "<red>Off"
        }
        is SetupStep.Choice -> {
            val value = controller.currentValue(step.configPath)
            "<gray>Currently: <white>" + (step.formatCurrent?.invoke(value) ?: value?.toString() ?: "default")
        }
    }

    private fun buttons(step: SetupStep, index: Int): String {
        val b = StringBuilder()
        when (step) {
            is SetupStep.Toggle -> {
                val missingPlugin = step.requiresPlugin?.let { !Bukkit.getPluginManager().isPluginEnabled(it) } ?: false
                if (missingPlugin) {
                    b.append("<dark_gray>[${step.requiresPlugin} is not installed]")
                } else {
                    b.append(link("/mobbuckets setup enable $index", "<green>[Turn on]", "Turn this on"))
                }
                b.append(" ").append(link("/mobbuckets setup disable $index", "<red>[Turn off]", "Turn this off"))
            }
            is SetupStep.Choice -> {
                step.options.forEach { opt ->
                    val label = messages.template(opt.labelKey) ?: opt.optionId
                    b.append(link("/mobbuckets setup set $index ${opt.optionId}", "<aqua>[$label]", "Use this")).append(" ")
                }
            }
        }
        b.append("\n")
        if (index > 0) b.append(link("/mobbuckets setup prev $index", "<gray>[Back]", "Back one question")).append("  ")
        b.append(link("/mobbuckets setup skip $index", "<gray>[Skip]", "Leave it as it is and go on"))
        b.append("\n")
        b.append(link("/mobbuckets setup pause $index", "<yellow>[Pause]", "Carry on later with /mobbuckets setup continue"))
        b.append("  ").append(link("/mobbuckets setup stop", "<red>[Stop]", "End the tour"))
        return b.toString()
    }

    private fun link(command: String, label: String, hover: String): String =
        "<click:run_command:'$command'><hover:show_text:'<gray>$hover'>$label</hover></click>"
}

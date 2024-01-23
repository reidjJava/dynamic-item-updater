package me.reidj.dynamicitemupdater.command.impl

import me.reidj.dynamicitemupdater.app
import me.reidj.dynamicitemupdater.command.ICommand
import me.reidj.hikari.HikariAPI
import me.reidj.hikari.command.CommandExecutor
import me.reidj.hikari.command.CommandManager
import org.bukkit.Material
import org.bukkit.entity.Player

class ItemAddConfigCommand : ICommand {
    override fun regCommand() {
        CommandManager.regCommand(object : CommandExecutor {
            override fun execute(player: Player, vararg args: String): String {
                if (isOp(player)) return HikariAPI.error("Недостаточно прав!")
                if (args.isEmpty()) return HikariAPI.error("Укажите аргумент!")

                val itemInHand = player.itemInHand ?: return ""

                if (itemInHand.type == Material.AIR) HikariAPI.error("Возьмите в руку предмет!")

                val itemPath = "items.${args[0]}"
                val itemConfig = app.config
                val itemMeta = itemInHand.itemMeta

                with(itemConfig) {
                    set("$itemPath.id", itemInHand.typeId)
                    set("$itemPath.name", itemMeta.displayName)
                    set("$itemPath.amount", itemInHand.amount)
                    set("$itemPath.lore", itemMeta.lore)
                    set("$itemPath.enchantments", itemMeta.enchants.map { "${it.key.name}:${it.value}" })
                }

                app.saveConfig()

                return HikariAPI.fine("Предмет успешно добавлен!")
            }
        }, "dynamicitemadd", "dia")
    }
}
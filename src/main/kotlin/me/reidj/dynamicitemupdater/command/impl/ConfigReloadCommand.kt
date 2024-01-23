package me.reidj.dynamicitemupdater.command.impl

import me.reidj.dynamicitemupdater.app
import me.reidj.dynamicitemupdater.command.ICommand
import me.reidj.hikari.HikariAPI
import me.reidj.hikari.command.CommandExecutor
import me.reidj.hikari.command.CommandManager
import org.bukkit.entity.Player

class ConfigReloadCommand : ICommand {

    override fun regCommand() {
        CommandManager.regCommand(object : CommandExecutor {
            override fun execute(player: Player, vararg args: String): String {
                if (isOp(player)) return HikariAPI.error("Недостаточно прав!")

                app.reloadConfig()
                app.itemManager.run {
                    itemMap.clear()
                    loadItem()
                }

                return HikariAPI.fine("Конфигурация успешно перезагружена!")
            }
        }, "dynamicitemreload", "dir")
    }
}
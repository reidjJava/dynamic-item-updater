package me.reidj.dynamicitemupdater.command.impl

import me.reidj.dynamicitemupdater.app
import me.reidj.dynamicitemupdater.command.ICommand
import me.reidj.hikari.HikariAPI
import me.reidj.hikari.command.CommandExecutor
import me.reidj.hikari.command.CommandManager
import org.bukkit.craftbukkit.v1_6_R3.inventory.CraftItemStack
import org.bukkit.entity.Player

class GiveItemCommand : ICommand {

    override fun regCommand() {
        CommandManager.regCommand(object : CommandExecutor {
            override fun execute(player: Player, vararg args: String): String {
                if (isOp(player)) return HikariAPI.error("Недостаточно прав!")
                if (args.isEmpty()) return HikariAPI.error("Укажите аргумент!")

                val itemStack = app.itemManager.itemMap[args[0]] ?: return HikariAPI.error("Предмет не найден!")

                player.inventory.addItem(itemStack)

                println(CraftItemStack.asNMSCopy(itemStack).tag)

                return HikariAPI.fine("Успешно!")
            }
        }, "giveitem", "gi")
    }
}
package me.reidj.dynamicitemupdater.command.impl

import me.reidj.dynamicitemupdater.app
import me.reidj.dynamicitemupdater.command.ICommand
import me.reidj.hikari.HikariAPI
import me.reidj.hikari.command.CommandExecutor
import me.reidj.hikari.command.CommandManager
import org.bukkit.craftbukkit.v1_6_R3.inventory.CraftItemStack
import org.bukkit.entity.Player

class CheckNbtCommand : ICommand {
    override fun regCommand() {
        CommandManager.regCommand(object : CommandExecutor {
            override fun execute(player: Player, vararg args: String): String {

                println(CraftItemStack.asNMSCopy(player.itemInHand).tag)

                return HikariAPI.fine("Успешно!")
            }
        }, "checknbt", "cn")
    }
}
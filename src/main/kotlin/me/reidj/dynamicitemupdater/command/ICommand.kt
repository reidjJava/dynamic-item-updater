package me.reidj.dynamicitemupdater.command

import org.bukkit.entity.Player

interface ICommand {

    fun regCommand()

    fun isOp(player: Player) = !player.isOp
}
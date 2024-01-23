package me.reidj.dynamicitemupdater.listener

import me.reidj.dynamicitemupdater.app
import me.reidj.dynamicitemupdater.manager.ItemManager
import org.bukkit.craftbukkit.v1_6_R3.inventory.CraftItemStack
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerJoinEvent

class PlayerConnectionHandler : Listener {

    @EventHandler
    fun PlayerJoinEvent.handle() {
        player.inventory
            .filterNotNull()
            .forEach { ItemManager.handleDynamicItemEvent(it, player.inventory) }
    }
}
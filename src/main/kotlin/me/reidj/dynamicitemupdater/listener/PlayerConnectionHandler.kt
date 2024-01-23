package me.reidj.dynamicitemupdater.listener

import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerJoinEvent
import org.bukkit.event.player.PlayerQuitEvent

class PlayerConnectionHandler : Listener {

    @EventHandler
    fun PlayerJoinEvent.handle() {
    }

    @EventHandler
    fun PlayerQuitEvent.handle() {

    }
}
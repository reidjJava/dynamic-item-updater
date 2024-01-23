package me.reidj.dynamicitemupdater.listener

import me.reidj.dynamicitemupdater.manager.ItemManager
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.inventory.InventoryOpenEvent

class PlayerOpenInventoryHandler : Listener {

    @EventHandler
    fun InventoryOpenEvent.handle() {
        inventory.contents
            .filterNotNull()
            .forEach { ItemManager.handleDynamicItemEvent(it, inventory) }
    }
}
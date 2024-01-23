package me.reidj.dynamicitemupdater.listener

import me.reidj.dynamicitemupdater.app
import me.reidj.dynamicitemupdater.manager.ItemManager.Companion.getDynamicItemKey
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerPickupItemEvent

class PlayerPickupHandler : Listener {

    @EventHandler
    fun PlayerPickupItemEvent.handle() {
        val itemStack = item.itemStack
        val key = getDynamicItemKey(itemStack) ?: return
        val newItemStack = app.itemManager.itemMap[key] ?: return

        if (newItemStack != itemStack) {
            item.remove()
            isCancelled = true
            player.inventory.addItem(newItemStack)
        }
    }
}
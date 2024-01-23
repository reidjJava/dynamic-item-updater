package me.reidj.dynamicitemupdater.manager

import me.reidj.dynamicitemupdater.app
import me.reidj.hikari.HikariAPI.Companion.nbt
import me.reidj.hikari.item.Item
import org.bukkit.craftbukkit.v1_6_R3.inventory.CraftItemStack
import org.bukkit.enchantments.Enchantment
import org.bukkit.inventory.Inventory
import org.bukkit.inventory.ItemStack

private const val TAG_KEY = "dynamicitem"

class ItemManager {

    val itemMap = mutableMapOf<String, ItemStack>()

    fun loadItem() {
        val configurationSection = app.config.getConfigurationSection("items.")
        configurationSection.getKeys(false).forEach { key ->
            itemMap[key] = Item {
                id = configurationSection.getInt("$key.id")
                name = configurationSection.getString("$key.name")
                amount = configurationSection.getInt("$key.amount")
                itemLore = configurationSection.getStringList("$key.lore")
                configurationSection.getStringList("$key.enchantments").forEach {
                    val pair = it.split(":")
                    val enchantmentName = pair[0]
                    val enchantmentLvl = pair[1].toInt()
                    itemEnchantments[Enchantment.getByName(enchantmentName)] = enchantmentLvl
                }
            }.create().nbt("dynamicitem", key)
        }
    }

    companion object {
        fun getDynamicItemKey(craftItemStack: ItemStack): String? {
            val tag = CraftItemStack.asNMSCopy(craftItemStack).tag ?: return null
            return if (tag.hasKey(TAG_KEY)) tag.getString(TAG_KEY) else null
        }

        fun handleDynamicItemEvent(craftItemStack: ItemStack, container: Inventory?) {
            val key = getDynamicItemKey(craftItemStack) ?: return
            val newItemStack = app.itemManager.itemMap[key]

            if (newItemStack != craftItemStack) {
                container?.setItem(container.indexOf(craftItemStack), newItemStack)
            }
        }
    }
}

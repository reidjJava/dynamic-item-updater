package me.reidj.dynamicitemupdater.manager

import me.reidj.dynamicitemupdater.app
import me.reidj.hikari.HikariAPI.Companion.nbt
import me.reidj.hikari.item.Item
import org.bukkit.craftbukkit.v1_6_R3.inventory.CraftItemStack
import org.bukkit.enchantments.Enchantment
import org.bukkit.inventory.ItemStack

class ItemManager {

    private val itemMap = mutableMapOf<String, ItemStack>()

    init {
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
}

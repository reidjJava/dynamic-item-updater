package me.reidj.dynamicitemupdater

import me.reidj.dynamicitemupdater.command.impl.ConfigReloadCommand
import me.reidj.dynamicitemupdater.command.impl.GiveItemCommand
import me.reidj.dynamicitemupdater.listener.PlayerConnectionHandler
import me.reidj.dynamicitemupdater.manager.ItemManager
import me.reidj.hikari.HikariAPI
import me.reidj.hikari.plugin
import org.bukkit.plugin.java.JavaPlugin

lateinit var app: App

class App : JavaPlugin() {

    lateinit var itemManager: ItemManager

    override fun onEnable() {
        app = this
        plugin = this

        createConfig()

        itemManager = ItemManager()
        itemManager.loadItem()

        HikariAPI.events(
            PlayerConnectionHandler()
        )

        listOf(
            GiveItemCommand(),
            ConfigReloadCommand()
        ).forEach { it.regCommand() }
    }

    private fun createConfig() {
        config.options().copyDefaults(true)
        saveDefaultConfig()
    }
}
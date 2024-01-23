package me.reidj.dynamicitemupdater

import me.reidj.dynamicitemupdater.listener.PlayerConnectionHandler
import me.reidj.dynamicitemupdater.manager.ItemManager
import me.reidj.hikari.HikariAPI
import me.reidj.hikari.plugin
import org.bukkit.plugin.java.JavaPlugin

lateinit var app: App

class App : JavaPlugin() {

    override fun onEnable() {
        app = this
        plugin = this

        createConfig()

        ItemManager()

        HikariAPI.events(
            PlayerConnectionHandler()
        )
    }

    private fun createConfig() {
        config.options().copyDefaults(true)
        saveDefaultConfig()
    }
}
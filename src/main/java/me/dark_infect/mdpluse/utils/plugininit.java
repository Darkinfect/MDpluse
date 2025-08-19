package me.dark_infect.mdpluse.utils;

import me.dark_infect.mdpluse.MDpluse;
import me.dark_infect.mdpluse.commands.invseeCMD;
import me.dark_infect.mdpluse.commands.mdCMD;
import me.dark_infect.mdpluse.commands.ptCMD;
import me.dark_infect.mdpluse.commands.specCMD;
import me.dark_infect.mdpluse.listeners.banwordsListener;
import me.dark_infect.mdpluse.listeners.helpListener;
import org.bukkit.Bukkit;
import org.bukkit.plugin.PluginManager;

public class plugininit {
    private static MDpluse plugin = MDpluse.getInstance();
    private static PluginManager pluginManager = plugin.getInstance().getServer().getPluginManager();
    public static boolean init(){
        boolean start = true;
        try{
            registerCommand();
            registerEvent();
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
        return start;
    }
    private static void registerCommand(){
        plugin.getCommand("spec").setExecutor(new specCMD());
        plugin.getCommand("md").setExecutor(new mdCMD());
        plugin.getCommand("pt").setExecutor(new ptCMD());
        plugin.getCommand("invsee").setExecutor(new invseeCMD());
    }
    private static void registerEvent(){
        pluginManager.registerEvents(new banwordsListener(),plugin);
        pluginManager.registerEvents(new helpListener(),plugin);
    }

}

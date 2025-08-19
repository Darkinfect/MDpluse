package me.dark_infect.mdpluse;

import me.dark_infect.mdpluse.utils.plugininit;
import org.bukkit.plugin.java.JavaPlugin;

public final class MDpluse extends JavaPlugin {
    private static MDpluse instance;
    public static MDpluse getInstance(){
        return instance;
    }
    @Override
    public void onEnable() {
        instance = this;
        plugininit.init();
    }

    @Override
    public void onDisable() {
    }
}

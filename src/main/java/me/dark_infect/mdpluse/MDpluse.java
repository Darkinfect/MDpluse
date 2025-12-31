package me.dark_infect.mdpluse;

import lombok.Getter;
import me.dark_infect.mdpluse.utils.PlugIninit;
import org.bukkit.plugin.java.JavaPlugin;

public final class MDpluse extends JavaPlugin {
    @Getter
    private static MDpluse instance;

    @Override
    public void onEnable() {
        instance = this;
        if(!PlugIninit.init()) throw new Error("Plugin not loaded!");
    }

    @Override
    public void onDisable() {
    }
}

package at.arteshow.improvement;

import org.bukkit.plugin.java.JavaPlugin;

public final class Improvement extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("Improvement has been enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("Improvement has been disabled!");
    }
}

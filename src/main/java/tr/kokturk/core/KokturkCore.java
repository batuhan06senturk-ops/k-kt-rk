package tr.kokturk.core;

import org.bukkit.plugin.java.JavaPlugin;
import tr.kokturk.core.bootstrap.CommandRegistrar;
import tr.kokturk.core.config.ConfigService;

public final class KokturkCore extends JavaPlugin {

    private ConfigService configService;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        configService = new ConfigService(this);
        configService.load();
        new CommandRegistrar(this, configService).registerAll();
        getLogger().info("KokturkCore " + getPluginMeta().getVersion() + " etkinleştirildi.");
    }

    @Override
    public void onDisable() {
        getLogger().info("KokturkCore devre dışı bırakıldı.");
    }
}

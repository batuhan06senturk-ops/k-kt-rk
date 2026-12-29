package tr.kokturk.core.config;

import org.bukkit.plugin.java.JavaPlugin;

public final class ConfigService {

    private final JavaPlugin plugin;
    private Settings settings;

    public ConfigService(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    public void load() {
        plugin.reloadConfig();
        settings = new Settings(
                plugin.getConfig().getString("sunucu-adi"),
                plugin.getConfig().getBoolean("hata-ayiklama", false));
        if (settings.debug()) {
            plugin.getLogger().info("Hata ayıklama açık. Ayarlar: " + settings);
        }
    }

    public Settings settings() {
        return settings;
    }
}

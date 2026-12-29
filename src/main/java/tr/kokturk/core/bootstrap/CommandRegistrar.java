package tr.kokturk.core.bootstrap;

import java.util.Objects;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;
import tr.kokturk.core.commands.KokturkCommand;
import tr.kokturk.core.config.ConfigService;

public final class CommandRegistrar {

    private final JavaPlugin plugin;
    private final ConfigService configService;

    public CommandRegistrar(JavaPlugin plugin, ConfigService configService) {
        this.plugin = plugin;
        this.configService = configService;
    }

    public void registerAll() {
        PluginCommand command = Objects.requireNonNull(
                plugin.getCommand("kokturk"), "plugin.yml içinde 'kokturk' komutu yok");
        KokturkCommand executor = new KokturkCommand(plugin, configService);
        command.setExecutor(executor);
        command.setTabCompleter(executor);
    }
}

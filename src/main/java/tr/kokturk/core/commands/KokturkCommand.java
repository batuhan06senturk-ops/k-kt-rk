package tr.kokturk.core.commands;

import java.util.List;
import java.util.logging.Level;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;
import org.bukkit.plugin.java.JavaPlugin;
import tr.kokturk.core.config.ConfigService;

public final class KokturkCommand implements TabExecutor {

    private static final String ADMIN = "kokturk.admin";

    private final JavaPlugin plugin;
    private final ConfigService configService;

    public KokturkCommand(JavaPlugin plugin, ConfigService configService) {
        this.plugin = plugin;
        this.configService = configService;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        Subcommand sub = Subcommand.parse(args).orElse(null);
        if (sub == null) {
            send(sender, "Bilinmeyen alt komut. /kokturk yardim", NamedTextColor.RED);
            return true;
        }
        if (sub.adminOnly() && !sender.hasPermission(ADMIN)) {
            send(sender, "Bu komut için yetkin yok.", NamedTextColor.RED);
            return true;
        }
        switch (sub) {
            case HELP -> Subcommand.suggestions("", sender.hasPermission(ADMIN))
                    .forEach(name -> send(sender, "/kokturk " + name, NamedTextColor.YELLOW));
            case INFO -> send(sender, configService.settings().serverName()
                    + " | KokturkCore " + plugin.getPluginMeta().getVersion(), NamedTextColor.GOLD);
            case RELOAD -> reload(sender);
        }
        return true;
    }

    private void reload(CommandSender sender) {
        try {
            configService.load();
            send(sender, "Yapılandırma yenilendi.", NamedTextColor.GREEN);
        } catch (RuntimeException e) {
            plugin.getLogger().log(Level.SEVERE, "Yapılandırma yenilenemedi", e);
            send(sender, "Yapılandırma yenilenemedi, konsola bak.", NamedTextColor.RED);
        }
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        return args.length == 1
                ? Subcommand.suggestions(args[0], sender.hasPermission(ADMIN))
                : List.of();
    }

    private void send(CommandSender sender, String text, NamedTextColor color) {
        sender.sendMessage(Component.text(text, color));
    }
}

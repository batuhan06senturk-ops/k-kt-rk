package tr.kokturk.core.commands;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

public enum Subcommand {
    HELP("yardim", false),
    INFO("bilgi", false),
    RELOAD("yenile", true);

    private final String label;
    private final boolean adminOnly;

    Subcommand(String label, boolean adminOnly) {
        this.label = label;
        this.adminOnly = adminOnly;
    }

    public String label() {
        return label;
    }

    public boolean adminOnly() {
        return adminOnly;
    }

    /** Argüman yoksa yardım döner; "yardım" yazımı da kabul edilir. */
    public static Optional<Subcommand> parse(String[] args) {
        if (args.length == 0) {
            return Optional.of(HELP);
        }
        // Sunucunun dil ayarından bağımsız küçük harfe çevirme.
        String input = args[0].toLowerCase(Locale.ROOT).replace('ı', 'i');
        return Arrays.stream(values()).filter(s -> s.label.equals(input)).findFirst();
    }

    public static List<String> suggestions(String prefix, boolean admin) {
        String start = prefix.toLowerCase(Locale.ROOT);
        return Arrays.stream(values())
                .filter(s -> admin || !s.adminOnly)
                .map(Subcommand::label)
                .filter(l -> l.startsWith(start))
                .toList();
    }
}

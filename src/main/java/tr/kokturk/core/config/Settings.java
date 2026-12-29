package tr.kokturk.core.config;

/** Doğrulanmış, değiştirilemez ayarlar. */
public record Settings(String serverName, boolean debug) {

    public static final String DEFAULT_SERVER_NAME = "KÖKTÜRK";

    public Settings {
        if (serverName == null || serverName.isBlank()) {
            serverName = DEFAULT_SERVER_NAME;
        }
    }
}

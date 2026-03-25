package fr.alban.common.config;

public class EffectiveCoreConfig {

    public static String creativeTabDisplayName;
    public static String grinderBlockedMessage;

    public static void copyFromLocalConfig() {
        creativeTabDisplayName = CoreConfig.creativeTabDisplayName;
        grinderBlockedMessage = CoreConfig.grinderBlockedMessage;
    }
}
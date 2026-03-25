package fr.alban.common.config;

import net.minecraftforge.common.config.Configuration;

import java.io.File;

public class CoreConfig {

    private static Configuration config;

    public static String creativeTabDisplayName;
    public static String grinderBlockedMessage;

    public static void init(File file) {
        if (config == null) {
            config = new Configuration(file);
            load();
        }
    }

    public static void load() {
        try {
            String category = "core.general";
            config.addCustomCategoryComment(category,
                    "Global core settings for Alban Mod.\n" +
                            "These settings affect shared systems and general display values.");

            creativeTabDisplayName = config.getString(
                    "creativeTabDisplayName",
                    category,
                    "Alban Tab",
                    "Displayed name used for the creative tab."
            );

            grinderBlockedMessage = config.getString(
                    "grinderBlockedMessage",
                    category,
                    "Tu ne peux pas ouvrir pendant que tu grind.",
                    "Message affiche au-dessus de la hotbar quand le grinder ne peut pas etre ouvert pendant un traitement."
            );

        } catch (Exception e) {
            throw new RuntimeException("Failed to load CoreConfig", e);
        } finally {
            if (config.hasChanged()) {
                config.save();
            }
        }
    }

    public static Configuration getConfig() {
        return config;
    }
}
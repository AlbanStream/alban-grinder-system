package fr.alban.common.config;

import java.io.File;

public class ModConfigLoader {

    public static void init(File configDir) {
        File modFolder = new File(configDir, "alban");

        if (!modFolder.exists()) {
            modFolder.mkdirs();
        }

        CoreConfig.init(new File(modFolder, "core.cfg"));
        GrinderConfig.init(new File(modFolder, "grinder.cfg"));

        EffectiveCoreConfig.copyFromLocalConfig();
        EffectiveGrinderConfig.copyFromLocalConfig();
    }

    public static void reloadAll() {
        CoreConfig.load();
        GrinderConfig.load();

        EffectiveCoreConfig.copyFromLocalConfig();
        EffectiveGrinderConfig.copyFromLocalConfig();
    }
}
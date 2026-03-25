package fr.alban.common.config;

import net.minecraftforge.common.config.Configuration;

import java.io.File;

public class GrinderConfig {

    private static Configuration config;

    public static String displayName;
    public static String outputItemRegistryName;
    public static String[] allowedInputItems;
    public static boolean strictWhitelist;
    public static int maxOutputAmount;
    public static int slotCount;

    public static int grindTimeOneSlotSeconds;
    public static int grindTimeTwoSlotsSeconds;
    public static int grindTimeThreeSlotsSeconds;

    public static int input1X;
    public static int input1Y;
    public static int input2X;
    public static int input2Y;
    public static int input3X;
    public static int input3Y;

    public static int outputX;
    public static int outputY;

    public static int buttonX;
    public static int buttonY;

    public static int hotbarY;

    public static int guiXOffset;
    public static int guiYOffset;

    public static double chanceThreePowderPerWeed;

    public static void init(File file) {
        if (config == null) {
            config = new Configuration(file);
            load();
        }
    }

    public static void load() {
        try {
            String general = "grinder.general";
            config.addCustomCategoryComment(general,
                    "General grinder settings.\n" +
                            "These values control gameplay logic and displayed text.");

            grindTimeOneSlotSeconds = config.getInt(
                    "grindTimeOneSlotSeconds",
                    general,
                    3,
                    1,
                    3600,
                    "Temps de traitement en secondes quand 1 slot input est rempli."
            );

            grindTimeTwoSlotsSeconds = config.getInt(
                    "grindTimeTwoSlotsSeconds",
                    general,
                    6,
                    1,
                    3600,
                    "Temps de traitement en secondes quand 2 slots input sont remplis"
            );

            grindTimeThreeSlotsSeconds = config.getInt(
                    "grindTimeThreeSlotsSeconds",
                    general,
                    9,
                    1,
                    3600,
                    "Temps de traitement en secondes quand 3 slots input sont remplis"
            );


            displayName = config.getString(
                    "displayName",
                    general,
                    "Grinder",
                    "Displayed grinder item name."
            );

            outputItemRegistryName = config.getString(
                    "outputItemRegistryName",
                    general,
                    "opbsitems:canabistraite",
                    "Registry name of the item produced by the grinder."
            );

            allowedInputItems = config.getStringList(
                    "allowedInputItems",
                    general,
                    new String[]{"opbsitems:canabisfeuille"},
                    "Allowed input item registry names.\n" +
                            "Example: opbsitems:canabisfeuille,minecraft:dirt"
            );

            strictWhitelist = config.getBoolean(
                    "strictWhitelist",
                    general,
                    true,
                    "If true, only items listed in allowedInputItems are accepted."
            );

            maxOutputAmount = config.getInt(
                    "maxOutputAmount",
                    general,
                    6,
                    1,
                    64,
                    "Maximum powder amount produced in one grind."
            );

            slotCount = config.getInt(
                    "slotCount",
                    general,
                    3,
                    1,
                    18,
                    "Number of grinder input slots.\n" +
                            "Phase 1 uses 3 visual slots, but this value is already prepared for later expansion."
            );

            chanceThreePowderPerWeed = config.getFloat(
                    "chanceThreePowderPerWeed",
                    general,
                    0.33F,
                    0.0F,
                    1.0F,
                    "Chance for one input item to produce 3 powder instead of 1.\n" +
                            "0.0 = always 1 powder, 1.0 = always 3 powder."
            );

            String slots = "grinder.guiSlots";
            config.addCustomCategoryComment(slots,
                    "Slot positions inside the grinder GUI.");

            input1X = config.getInt("input1X", slots, 44, 0, 500, "X position of input slot 1.");
            input1Y = config.getInt("input1Y", slots, 35, 0, 500, "Y position of input slot 1.");

            input2X = config.getInt("input2X", slots, 62, 0, 500, "X position of input slot 2.");
            input2Y = config.getInt("input2Y", slots, 35, 0, 500, "Y position of input slot 2.");

            input3X = config.getInt("input3X", slots, 80, 0, 500, "X position of input slot 3.");
            input3Y = config.getInt("input3Y", slots, 35, 0, 500, "Y position of input slot 3.");

            outputX = config.getInt("outputX", slots, 134, 0, 500, "X position of output slot.");
            outputY = config.getInt("outputY", slots, 35, 0, 500, "Y position of output slot.");

            String gui = "grinder.guiLayout";
            config.addCustomCategoryComment(gui,
                    "GUI layout settings for the grinder.");

            buttonX = config.getInt("buttonX", gui, 98, 0, 500, "X position of the grind button.");
            buttonY = config.getInt("buttonY", gui, 34, 0, 500, "Y position of the grind button.");

            hotbarY = config.getInt("hotbarY", gui, 155, 0, 500, "Y position of the player hotbar inside the grinder GUI.");

            guiXOffset = config.getInt("guiXOffset", gui, 0, -500, 500, "Optional X offset for the full grinder GUI.");
            guiYOffset = config.getInt("guiYOffset", gui, 0, -500, 500, "Optional Y offset for the full grinder GUI.");

        } catch (Exception e) {
            throw new RuntimeException("Failed to load GrinderConfig", e);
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
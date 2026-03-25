package fr.alban.common.config;

public class EffectiveGrinderConfig {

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

    public static void copyFromLocalConfig() {
        displayName = GrinderConfig.displayName;
        outputItemRegistryName = GrinderConfig.outputItemRegistryName;
        allowedInputItems = GrinderConfig.allowedInputItems != null ? GrinderConfig.allowedInputItems.clone() : new String[0];
        strictWhitelist = GrinderConfig.strictWhitelist;
        maxOutputAmount = GrinderConfig.maxOutputAmount;
        slotCount = GrinderConfig.slotCount;

        grindTimeOneSlotSeconds = GrinderConfig.grindTimeOneSlotSeconds;
        grindTimeTwoSlotsSeconds = GrinderConfig.grindTimeTwoSlotsSeconds;
        grindTimeThreeSlotsSeconds = GrinderConfig.grindTimeThreeSlotsSeconds;


        input1X = GrinderConfig.input1X;
        input1Y = GrinderConfig.input1Y;
        input2X = GrinderConfig.input2X;
        input2Y = GrinderConfig.input2Y;
        input3X = GrinderConfig.input3X;
        input3Y = GrinderConfig.input3Y;

        outputX = GrinderConfig.outputX;
        outputY = GrinderConfig.outputY;

        buttonX = GrinderConfig.buttonX;
        buttonY = GrinderConfig.buttonY;

        hotbarY = GrinderConfig.hotbarY;

        guiXOffset = GrinderConfig.guiXOffset;
        guiYOffset = GrinderConfig.guiYOffset;

        chanceThreePowderPerWeed = GrinderConfig.chanceThreePowderPerWeed;
    }
}
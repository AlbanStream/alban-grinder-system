package fr.alban.common.network;

import fr.alban.common.config.EffectiveCoreConfig;
import fr.alban.common.config.EffectiveGrinderConfig;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class PacketSyncGrinderConfig implements IMessage {

    private String displayName;
    private String outputItemRegistryName;
    private String[] allowedInputItems;
    private boolean strictWhitelist;
    private int maxOutputAmount;
    private int slotCount;

    private int grindTimeOneSlotSeconds;
    private int grindTimeTwoSlotsSeconds;
    private int grindTimeThreeSlotsSeconds;

    private int input1X;
    private int input1Y;
    private int input2X;
    private int input2Y;
    private int input3X;
    private int input3Y;

    private int outputX;
    private int outputY;

    private int buttonX;
    private int buttonY;

    private int hotbarY;

    private int guiXOffset;
    private int guiYOffset;

    private double chanceThreePowderPerWeed;

    private String grinderBlockedMessage;

    public PacketSyncGrinderConfig() {
    }

    public PacketSyncGrinderConfig(boolean fromServerConfig) {
        this.displayName = EffectiveGrinderConfig.displayName;
        this.outputItemRegistryName = EffectiveGrinderConfig.outputItemRegistryName;
        this.allowedInputItems = EffectiveGrinderConfig.allowedInputItems != null
                ? EffectiveGrinderConfig.allowedInputItems.clone()
                : new String[0];
        this.strictWhitelist = EffectiveGrinderConfig.strictWhitelist;
        this.maxOutputAmount = EffectiveGrinderConfig.maxOutputAmount;
        this.slotCount = EffectiveGrinderConfig.slotCount;

        this.grindTimeOneSlotSeconds = EffectiveGrinderConfig.grindTimeOneSlotSeconds;
        this.grindTimeTwoSlotsSeconds = EffectiveGrinderConfig.grindTimeTwoSlotsSeconds;
        this.grindTimeThreeSlotsSeconds = EffectiveGrinderConfig.grindTimeThreeSlotsSeconds;

        this.input1X = EffectiveGrinderConfig.input1X;
        this.input1Y = EffectiveGrinderConfig.input1Y;
        this.input2X = EffectiveGrinderConfig.input2X;
        this.input2Y = EffectiveGrinderConfig.input2Y;
        this.input3X = EffectiveGrinderConfig.input3X;
        this.input3Y = EffectiveGrinderConfig.input3Y;

        this.outputX = EffectiveGrinderConfig.outputX;
        this.outputY = EffectiveGrinderConfig.outputY;

        this.buttonX = EffectiveGrinderConfig.buttonX;
        this.buttonY = EffectiveGrinderConfig.buttonY;

        this.hotbarY = EffectiveGrinderConfig.hotbarY;

        this.guiXOffset = EffectiveGrinderConfig.guiXOffset;
        this.guiYOffset = EffectiveGrinderConfig.guiYOffset;

        this.chanceThreePowderPerWeed = EffectiveGrinderConfig.chanceThreePowderPerWeed;

        this.grinderBlockedMessage = EffectiveCoreConfig.grinderBlockedMessage;
    }

    @Override
    public void toBytes(ByteBuf buf) {
        ByteBufUtils.writeUTF8String(buf, displayName != null ? displayName : "");
        ByteBufUtils.writeUTF8String(buf, outputItemRegistryName != null ? outputItemRegistryName : "");

        buf.writeInt(allowedInputItems != null ? allowedInputItems.length : 0);
        if (allowedInputItems != null) {
            for (String item : allowedInputItems) {
                ByteBufUtils.writeUTF8String(buf, item != null ? item : "");
            }
        }

        buf.writeInt(grindTimeOneSlotSeconds);
        buf.writeInt(grindTimeTwoSlotsSeconds);
        buf.writeInt(grindTimeThreeSlotsSeconds);

        buf.writeBoolean(strictWhitelist);
        buf.writeInt(maxOutputAmount);
        buf.writeInt(slotCount);

        buf.writeInt(input1X);
        buf.writeInt(input1Y);
        buf.writeInt(input2X);
        buf.writeInt(input2Y);
        buf.writeInt(input3X);
        buf.writeInt(input3Y);

        buf.writeInt(outputX);
        buf.writeInt(outputY);

        buf.writeInt(buttonX);
        buf.writeInt(buttonY);

        buf.writeInt(hotbarY);

        buf.writeInt(guiXOffset);
        buf.writeInt(guiYOffset);

        buf.writeDouble(chanceThreePowderPerWeed);

        ByteBufUtils.writeUTF8String(buf, grinderBlockedMessage != null ? grinderBlockedMessage : "");
    }

    @Override
    public void fromBytes(ByteBuf buf) {
        displayName = ByteBufUtils.readUTF8String(buf);
        outputItemRegistryName = ByteBufUtils.readUTF8String(buf);

        int length = buf.readInt();
        allowedInputItems = new String[length];
        for (int i = 0; i < length; i++) {
            allowedInputItems[i] = ByteBufUtils.readUTF8String(buf);
        }

        grindTimeOneSlotSeconds = buf.readInt();
        grindTimeTwoSlotsSeconds = buf.readInt();
        grindTimeThreeSlotsSeconds = buf.readInt();

        strictWhitelist = buf.readBoolean();
        maxOutputAmount = buf.readInt();
        slotCount = buf.readInt();

        input1X = buf.readInt();
        input1Y = buf.readInt();
        input2X = buf.readInt();
        input2Y = buf.readInt();
        input3X = buf.readInt();
        input3Y = buf.readInt();

        outputX = buf.readInt();
        outputY = buf.readInt();

        buttonX = buf.readInt();
        buttonY = buf.readInt();

        hotbarY = buf.readInt();

        guiXOffset = buf.readInt();
        guiYOffset = buf.readInt();

        chanceThreePowderPerWeed = buf.readDouble();

        grinderBlockedMessage = ByteBufUtils.readUTF8String(buf);
    }

    public static class Handler implements IMessageHandler<PacketSyncGrinderConfig, IMessage> {

        @Override
        public IMessage onMessage(PacketSyncGrinderConfig message, MessageContext ctx) {
            net.minecraft.client.Minecraft.getMinecraft().addScheduledTask(() -> {
                EffectiveGrinderConfig.displayName = message.displayName;
                EffectiveGrinderConfig.outputItemRegistryName = message.outputItemRegistryName;
                EffectiveGrinderConfig.allowedInputItems = message.allowedInputItems != null
                        ? message.allowedInputItems.clone()
                        : new String[0];
                EffectiveGrinderConfig.strictWhitelist = message.strictWhitelist;
                EffectiveGrinderConfig.maxOutputAmount = message.maxOutputAmount;
                EffectiveGrinderConfig.slotCount = message.slotCount;

                EffectiveGrinderConfig.grindTimeOneSlotSeconds = message.grindTimeOneSlotSeconds;
                EffectiveGrinderConfig.grindTimeTwoSlotsSeconds = message.grindTimeTwoSlotsSeconds;
                EffectiveGrinderConfig.grindTimeThreeSlotsSeconds = message.grindTimeThreeSlotsSeconds;

                EffectiveGrinderConfig.input1X = message.input1X;
                EffectiveGrinderConfig.input1Y = message.input1Y;
                EffectiveGrinderConfig.input2X = message.input2X;
                EffectiveGrinderConfig.input2Y = message.input2Y;
                EffectiveGrinderConfig.input3X = message.input3X;
                EffectiveGrinderConfig.input3Y = message.input3Y;

                EffectiveGrinderConfig.outputX = message.outputX;
                EffectiveGrinderConfig.outputY = message.outputY;

                EffectiveGrinderConfig.buttonX = message.buttonX;
                EffectiveGrinderConfig.buttonY = message.buttonY;

                EffectiveGrinderConfig.hotbarY = message.hotbarY;

                EffectiveGrinderConfig.guiXOffset = message.guiXOffset;
                EffectiveGrinderConfig.guiYOffset = message.guiYOffset;

                EffectiveGrinderConfig.chanceThreePowderPerWeed = message.chanceThreePowderPerWeed;

                EffectiveCoreConfig.grinderBlockedMessage = message.grinderBlockedMessage;
            });

            return null;
        }
    }
}
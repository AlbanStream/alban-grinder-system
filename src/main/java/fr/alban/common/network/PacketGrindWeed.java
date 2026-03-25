package fr.alban.common.network;

import fr.alban.common.gui.ContainerGrinder;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.Container;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class PacketGrindWeed implements IMessage {

    public PacketGrindWeed() {
    }

    @Override
    public void toBytes(ByteBuf buf) {
    }

    @Override
    public void fromBytes(ByteBuf buf) {
    }

    public static class Handler implements IMessageHandler<PacketGrindWeed, IMessage> {

        @Override
        public IMessage onMessage(PacketGrindWeed message, MessageContext ctx) {
            EntityPlayerMP player = ctx.getServerHandler().player;

            player.getServerWorld().addScheduledTask(() -> {
                Container container = player.openContainer;

                if (container instanceof ContainerGrinder) {
                    ContainerGrinder grinder = (ContainerGrinder) container;
                    grinder.startGrinding();

                    // Ferme le GUI juste après le lancement
                    if (grinder.isGrinding()) {
                        player.closeScreen();
                    }
                }
            });

            return null;
        }
    }
}
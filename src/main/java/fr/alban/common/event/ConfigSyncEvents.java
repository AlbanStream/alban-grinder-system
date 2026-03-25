package fr.alban.common.event;

import fr.alban.common.ModNetwork;
import fr.alban.common.network.PacketSyncGrinderConfig;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;

public class ConfigSyncEvents {

    @SubscribeEvent
    public void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.player instanceof EntityPlayerMP) {
            ModNetwork.INSTANCE.sendTo(new PacketSyncGrinderConfig(true), (EntityPlayerMP) event.player);
        }
    }
}
package fr.alban.common;

import fr.alban.common.network.PacketGrindWeed;
import fr.alban.common.network.PacketSyncGrinderConfig;
import fr.alban.common.reference.Reference;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.relauncher.Side;

public class ModNetwork {

    public static final SimpleNetworkWrapper INSTANCE = NetworkRegistry.INSTANCE.newSimpleChannel(Reference.MOD_ID);

    public static void registerMessages() {
        INSTANCE.registerMessage(PacketGrindWeed.Handler.class, PacketGrindWeed.class, 0, Side.SERVER);
        INSTANCE.registerMessage(PacketSyncGrinderConfig.Handler.class, PacketSyncGrinderConfig.class, 1, Side.CLIENT);
    }
}
package fr.alban;

import fr.alban.common.CommonProxy;
import fr.alban.common.ModNetwork;
import fr.alban.common.config.ModConfigLoader;
import fr.alban.common.event.ConfigSyncEvents;
import fr.alban.common.event.GrinderEvents;
import fr.alban.common.gui.ModGuiHandler;
import fr.alban.common.init.ModItems;
import fr.alban.common.reference.Reference;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import fr.alban.common.event.GrinderTickHandler;

@Mod(modid = Reference.MOD_ID, name = Reference.NAME, version = Reference.VERSION)
public class AlbanMod {

    @Mod.Instance
    public static AlbanMod instance;

    @SidedProxy(clientSide = Reference.CLIENT_PROXY_CLASS, serverSide = Reference.COMMON_PROXY_CLASS)
    public static CommonProxy proxy;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        ModConfigLoader.init(event.getModConfigurationDirectory());

        ModItems.registerItems();
        proxy.registerItemRenderer();

        MinecraftForge.EVENT_BUS.register(new GrinderEvents());
        MinecraftForge.EVENT_BUS.register(new ConfigSyncEvents());
        MinecraftForge.EVENT_BUS.register(new GrinderTickHandler());

        NetworkRegistry.INSTANCE.registerGuiHandler(this, new ModGuiHandler());
        ModNetwork.registerMessages();
    }
}
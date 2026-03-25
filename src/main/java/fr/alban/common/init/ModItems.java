package fr.alban.common.init;

import fr.alban.common.item.grinder.ItemGrinder;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public class ModItems {

    public static final Item GRINDER = new ItemGrinder();

    public static void registerItems() {
        ForgeRegistries.ITEMS.register(GRINDER);
    }
}
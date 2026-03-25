package fr.alban.common.tabs;

import fr.alban.common.config.CoreConfig;
import fr.alban.common.init.ModItems;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;

public class AlbanCreativeTab extends CreativeTabs {

    public AlbanCreativeTab() {
        super("alban_tab");
    }

    @Override
    public ItemStack getTabIconItem() {
        return new ItemStack(ModItems.GRINDER);
    }

    @Override
    public String getTranslatedTabLabel() {
        return fr.alban.common.config.EffectiveCoreConfig.creativeTabDisplayName;
    }
}
package fr.alban.common.item;

import fr.alban.common.config.GrinderConfig;
import net.minecraft.item.Item;

public class ItemBase extends Item {

    protected final String name;

    public ItemBase(String name) {
        this.name = name;
        setRegistryName(name);
        setUnlocalizedName(name);
    }

    @Override
    public String getItemStackDisplayName(net.minecraft.item.ItemStack stack) {
        if ("grinder".equals(this.name)) {
            return fr.alban.common.config.EffectiveGrinderConfig.displayName;
        }

        return super.getItemStackDisplayName(stack);
    }
}
package fr.alban.common.gui;

import fr.alban.client.gui.GuiGrinder;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class ModGuiHandler implements IGuiHandler {

    @Override
    public Object getServerGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
        if (ID == 0) {
            EnumHand hand = (x == 0) ? EnumHand.MAIN_HAND : EnumHand.OFF_HAND;
            ItemStack stack = player.getHeldItem(hand);

            if (!stack.isEmpty()) {
                return new ContainerGrinder(player.inventory, stack);
            }
        }

        return null;
    }

    @Override
    public Object getClientGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
        if (ID == 0) {
            EnumHand hand = (x == 0) ? EnumHand.MAIN_HAND : EnumHand.OFF_HAND;
            ItemStack stack = player.getHeldItem(hand);

            if (!stack.isEmpty()) {
                return new GuiGrinder(player.inventory, stack);
            }
        }

        return null;
    }
}
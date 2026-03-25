package fr.alban.common.event;

import fr.alban.common.init.ModItems;
import fr.alban.common.gui.ContainerGrinder;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public class GrinderTickHandler {

    @SubscribeEvent
    public void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }

        EntityPlayer player = event.player;

        if (player.world.isRemote) {
            return;
        }

        for (ItemStack stack : player.inventory.mainInventory) {
            if (!stack.isEmpty() && stack.getItem() == ModItems.GRINDER) {
                ContainerGrinder.tickGrinding(stack);
            }
        }

        for (ItemStack stack : player.inventory.offHandInventory) {
            if (!stack.isEmpty() && stack.getItem() == ModItems.GRINDER) {
                ContainerGrinder.tickGrinding(stack);
            }
        }
    }
}
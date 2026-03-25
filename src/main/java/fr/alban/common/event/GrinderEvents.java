package fr.alban.common.event;

import fr.alban.AlbanMod;
import fr.alban.common.config.EffectiveCoreConfig;
import fr.alban.common.init.ModItems;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class GrinderEvents {

    @SubscribeEvent
    public void onRightClickItem(PlayerInteractEvent.RightClickItem event) {
        World world = event.getWorld();
        EntityPlayer player = event.getEntityPlayer();
        EnumHand hand = event.getHand();
        ItemStack stack = player.getHeldItem(hand);

        if (stack.isEmpty() || stack.getItem() != ModItems.GRINDER) {
            return;
        }

        if (isGrinding(stack)) {
            if (!world.isRemote) {
                String msg = EffectiveCoreConfig.grinderBlockedMessage != null && !EffectiveCoreConfig.grinderBlockedMessage.trim().isEmpty()
                        ? EffectiveCoreConfig.grinderBlockedMessage
                        : "Tu ne peux pas ouvrir pendant que tu grind.";

                player.sendStatusMessage(
                        new TextComponentString(TextFormatting.RED + msg),
                        true
                );
            }

            event.setCanceled(true);
            event.setCancellationResult(EnumActionResult.FAIL);
            return;
        }

        if (!world.isRemote) {
            player.openGui(AlbanMod.instance, 0, world, hand == EnumHand.MAIN_HAND ? 0 : 1, 0, 0);
        }

        event.setCanceled(true);
        event.setCancellationResult(EnumActionResult.SUCCESS);
    }

    private boolean isGrinding(ItemStack stack) {
        if (stack.isEmpty() || !stack.hasTagCompound()) {
            return false;
        }

        NBTTagCompound tag = stack.getTagCompound();
        return tag != null && tag.getBoolean("Grinding");
    }
}
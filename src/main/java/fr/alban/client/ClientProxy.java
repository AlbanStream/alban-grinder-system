package fr.alban.client;

import fr.alban.common.CommonProxy;
import fr.alban.common.init.ModItems;
import fr.alban.common.reference.Reference;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.ModelLoader;

public class ClientProxy extends CommonProxy {

    @Override
    public void registerItemRenderer() {
        ModelLoader.setCustomModelResourceLocation(
                ModItems.GRINDER,
                0,
                new ModelResourceLocation(Reference.MOD_ID + ":grinder", "inventory")
        );

        ModItems.GRINDER.addPropertyOverride(new ResourceLocation("state"), (ItemStack stack, net.minecraft.world.World worldIn, net.minecraft.entity.EntityLivingBase entityIn) -> {
            if (!stack.hasTagCompound()) {
                return 0.0F;
            }

            NBTTagCompound tag = stack.getTagCompound();
            if (tag == null) {
                return 0.0F;
            }

            // En train de grind = modèle plein
            if (tag.getBoolean("Grinding")) {
                return 2.0F;
            }

            if (!tag.hasKey("GrinderInventory")) {
                return 0.0F;
            }

            NBTTagList list = tag.getTagList("GrinderInventory", 10);

            boolean hasInput = false;
            boolean hasOutput = false;

            for (int i = 0; i < list.tagCount(); i++) {
                NBTTagCompound slotTag = list.getCompoundTagAt(i);
                int slot = slotTag.getInteger("Slot");

                if (slot >= 0 && slot <= 2) {
                    hasInput = true;
                }

                if (slot == 3) {
                    hasOutput = true;
                }
            }

            // S'il y a de l'input OU de l'output = grinder chargé
            if (hasInput || hasOutput) {
                return 1.0F;
            }

            return 0.0F;
        });
    }
}
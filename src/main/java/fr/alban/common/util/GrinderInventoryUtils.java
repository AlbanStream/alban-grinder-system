package fr.alban.common.util;

import net.minecraft.inventory.InventoryBasic;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;

public class GrinderInventoryUtils {

    public static void loadInventoryFromStack(ItemStack grinderStack, InventoryBasic inventory) {
        if (!grinderStack.hasTagCompound()) {
            return;
        }

        NBTTagCompound tag = grinderStack.getTagCompound();
        if (tag == null || !tag.hasKey("GrinderInventory")) {
            return;
        }

        NBTTagList list = tag.getTagList("GrinderInventory", 10);

        for (int i = 0; i < list.tagCount(); i++) {
            NBTTagCompound slotTag = list.getCompoundTagAt(i);
            int slot = slotTag.getInteger("Slot");

            if (slot >= 0 && slot < inventory.getSizeInventory()) {
                inventory.setInventorySlotContents(slot, new ItemStack(slotTag));
            }
        }
    }

    public static void saveInventoryToStack(ItemStack grinderStack, InventoryBasic inventory) {
        NBTTagCompound tag = grinderStack.hasTagCompound() ? grinderStack.getTagCompound() : new NBTTagCompound();
        NBTTagList list = new NBTTagList();

        for (int i = 0; i < inventory.getSizeInventory(); i++) {
            ItemStack stack = inventory.getStackInSlot(i);

            if (!stack.isEmpty()) {
                NBTTagCompound slotTag = new NBTTagCompound();
                slotTag.setInteger("Slot", i);
                stack.writeToNBT(slotTag);
                list.appendTag(slotTag);
            }
        }

        tag.setTag("GrinderInventory", list);
        grinderStack.setTagCompound(tag);
    }
}
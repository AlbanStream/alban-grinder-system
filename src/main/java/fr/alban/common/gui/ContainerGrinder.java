package fr.alban.common.gui;

import fr.alban.common.config.EffectiveGrinderConfig;
import fr.alban.common.util.GrinderInventoryUtils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.inventory.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

import java.util.Random;

public class ContainerGrinder extends Container {

    private final InventoryBasic grinderInventory;
    private final ItemStack grinderStack;

    private static final int SLOT_INPUT_1 = 0;
    private static final int SLOT_INPUT_2 = 1;
    private static final int SLOT_INPUT_3 = 2;
    private static final int SLOT_OUTPUT = 3;

    private static final int GRINDER_SLOT_COUNT = 4;

    private static final int HOTBAR_START = 4;
    private static final int HOTBAR_END = 13;

    public ContainerGrinder(InventoryPlayer playerInventory, ItemStack grinderStack) {
        this.grinderInventory = new InventoryBasic("Grinder", false, 4);
        this.grinderStack = grinderStack;

        GrinderInventoryUtils.loadInventoryFromStack(grinderStack, this.grinderInventory);

        this.addSlotToContainer(new Slot(grinderInventory, SLOT_INPUT_1, EffectiveGrinderConfig.input1X, EffectiveGrinderConfig.input1Y) {
            @Override
            public int getSlotStackLimit() {
                return 1;
            }

            @Override
            public boolean isItemValid(ItemStack stack) {
                return isValidInputItem(stack);
            }

            @Override
            public boolean canTakeStack(EntityPlayer playerIn) {
                return !isGrinding();
            }

            @Override
            public void onSlotChanged() {
                super.onSlotChanged();
                saveInventoryToStack();
            }
        });

        this.addSlotToContainer(new Slot(grinderInventory, SLOT_INPUT_2, EffectiveGrinderConfig.input2X, EffectiveGrinderConfig.input2Y) {
            @Override
            public int getSlotStackLimit() {
                return 1;
            }

            @Override
            public boolean isItemValid(ItemStack stack) {
                return isValidInputItem(stack);
            }

            @Override
            public boolean canTakeStack(EntityPlayer playerIn) {
                return !isGrinding();
            }

            @Override
            public void onSlotChanged() {
                super.onSlotChanged();
                saveInventoryToStack();
            }
        });

        this.addSlotToContainer(new Slot(grinderInventory, SLOT_INPUT_3, EffectiveGrinderConfig.input3X, EffectiveGrinderConfig.input3Y) {
            @Override
            public int getSlotStackLimit() {
                return 1;
            }

            @Override
            public boolean isItemValid(ItemStack stack) {
                return isValidInputItem(stack);
            }

            @Override
            public boolean canTakeStack(EntityPlayer playerIn) {
                return !isGrinding();
            }

            @Override
            public void onSlotChanged() {
                super.onSlotChanged();
                saveInventoryToStack();
            }
        });

        this.addSlotToContainer(new Slot(grinderInventory, SLOT_OUTPUT, EffectiveGrinderConfig.outputX, EffectiveGrinderConfig.outputY) {
            @Override
            public boolean isItemValid(ItemStack stack) {
                return false;
            }

            @Override
            public int getSlotStackLimit() {
                return EffectiveGrinderConfig.maxOutputAmount;
            }

            @Override
            public boolean canTakeStack(EntityPlayer playerIn) {
                return !isGrinding();
            }

            @Override
            public void onSlotChanged() {
                super.onSlotChanged();
                saveInventoryToStack();
            }
        });

        for (int col = 0; col < 9; ++col) {
            this.addSlotToContainer(new Slot(playerInventory, col, 8 + col * 18, EffectiveGrinderConfig.hotbarY));
        }
    }

    private void saveInventoryToStack() {
        GrinderInventoryUtils.saveInventoryToStack(this.grinderStack, this.grinderInventory);
    }

    private void refreshInventoryFromStack() {
        for (int i = 0; i < this.grinderInventory.getSizeInventory(); i++) {
            this.grinderInventory.setInventorySlotContents(i, ItemStack.EMPTY);
        }
        GrinderInventoryUtils.loadInventoryFromStack(this.grinderStack, this.grinderInventory);
    }

    private NBTTagCompound getOrCreateTag() {
        if (!this.grinderStack.hasTagCompound()) {
            this.grinderStack.setTagCompound(new NBTTagCompound());
        }
        return this.grinderStack.getTagCompound();
    }

    public boolean isGrinding() {
        NBTTagCompound tag = this.grinderStack.getTagCompound();
        return tag != null && tag.getBoolean("Grinding");
    }

    public int getGrindTimeRemaining() {
        NBTTagCompound tag = this.grinderStack.getTagCompound();
        return tag != null ? tag.getInteger("GrindTimeRemaining") : 0;
    }

    public int getGrindTimeTotal() {
        NBTTagCompound tag = this.grinderStack.getTagCompound();
        return tag != null ? tag.getInteger("GrindTimeTotal") : 0;
    }

    private Item getConfiguredOutputItem() {
        if (EffectiveGrinderConfig.outputItemRegistryName == null || EffectiveGrinderConfig.outputItemRegistryName.trim().isEmpty()) {
            return null;
        }

        ResourceLocation outputId = new ResourceLocation(EffectiveGrinderConfig.outputItemRegistryName.trim());
        return ForgeRegistries.ITEMS.getValue(outputId);
    }

    private boolean isAllowedByWhitelist(ItemStack stack) {
        if (stack.isEmpty()) {
            return false;
        }

        if (EffectiveGrinderConfig.allowedInputItems == null || EffectiveGrinderConfig.allowedInputItems.length == 0) {
            return !EffectiveGrinderConfig.strictWhitelist;
        }

        for (String entry : EffectiveGrinderConfig.allowedInputItems) {
            if (entry == null) {
                continue;
            }

            String trimmed = entry.trim();
            if (trimmed.isEmpty()) {
                continue;
            }

            ResourceLocation id = new ResourceLocation(trimmed);
            Item allowedItem = ForgeRegistries.ITEMS.getValue(id);

            if (allowedItem != null && stack.getItem() == allowedItem) {
                return true;
            }
        }

        return false;
    }

    private boolean isValidInputItem(ItemStack stack) {
        if (isGrinding()) {
            return false;
        }

        if (!grinderInventory.getStackInSlot(SLOT_OUTPUT).isEmpty()) {
            return false;
        }

        if (EffectiveGrinderConfig.strictWhitelist) {
            return isAllowedByWhitelist(stack);
        }

        return true;
    }

    private int countFilledInputSlots() {
        int filled = 0;

        for (int i = 0; i < 3; i++) {
            ItemStack stack = grinderInventory.getStackInSlot(i);
            if (!stack.isEmpty() && isAllowedByWhitelist(stack)) {
                filled++;
            }
        }

        return filled;
    }

    private int getConfiguredGrindSeconds(int filledSlots) {
        if (filledSlots <= 1) {
            return EffectiveGrinderConfig.grindTimeOneSlotSeconds;
        }
        if (filledSlots == 2) {
            return EffectiveGrinderConfig.grindTimeTwoSlotsSeconds;
        }
        return EffectiveGrinderConfig.grindTimeThreeSlotsSeconds;
    }

    public void startGrinding() {
        if (isGrinding()) {
            return;
        }

        if (!grinderInventory.getStackInSlot(SLOT_OUTPUT).isEmpty()) {
            return;
        }

        int filledSlots = countFilledInputSlots();
        if (filledSlots <= 0) {
            return;
        }

        int seconds = getConfiguredGrindSeconds(filledSlots);
        int totalTicks = seconds * 20;

        NBTTagCompound tag = getOrCreateTag();
        tag.setBoolean("Grinding", true);
        tag.setInteger("GrindTimeRemaining", totalTicks);
        tag.setInteger("GrindTimeTotal", totalTicks);

        saveInventoryToStack();
    }

    public static void tickGrinding(ItemStack grinderStack) {
        if (grinderStack.isEmpty() || !grinderStack.hasTagCompound()) {
            return;
        }

        NBTTagCompound tag = grinderStack.getTagCompound();
        if (tag == null || !tag.getBoolean("Grinding")) {
            return;
        }

        int remaining = tag.getInteger("GrindTimeRemaining");
        if (remaining > 0) {
            tag.setInteger("GrindTimeRemaining", remaining - 1);
            return;
        }

        finishGrinding(grinderStack);
    }

    private static void finishGrinding(ItemStack grinderStack) {
        InventoryBasic inventory = new InventoryBasic("Grinder", false, 4);
        GrinderInventoryUtils.loadInventoryFromStack(grinderStack, inventory);

        Item powderItem = null;
        if (EffectiveGrinderConfig.outputItemRegistryName != null && !EffectiveGrinderConfig.outputItemRegistryName.trim().isEmpty()) {
            powderItem = ForgeRegistries.ITEMS.getValue(new ResourceLocation(EffectiveGrinderConfig.outputItemRegistryName.trim()));
        }

        if (powderItem == null) {
            resetGrindingTag(grinderStack);
            GrinderInventoryUtils.saveInventoryToStack(grinderStack, inventory);
            return;
        }

        if (!inventory.getStackInSlot(SLOT_OUTPUT).isEmpty()) {
            resetGrindingTag(grinderStack);
            GrinderInventoryUtils.saveInventoryToStack(grinderStack, inventory);
            return;
        }

        int inputCount = 0;

        for (int i = 0; i < 3; i++) {
            ItemStack stack = inventory.getStackInSlot(i);
            if (!stack.isEmpty() && isAllowedStatic(stack)) {
                inputCount += stack.getCount();
            }
        }

        if (inputCount <= 0) {
            resetGrindingTag(grinderStack);
            GrinderInventoryUtils.saveInventoryToStack(grinderStack, inventory);
            return;
        }

        Random random = new Random();
        int result = 0;

        for (int i = 0; i < inputCount; i++) {
            result += 1;
            if (random.nextFloat() < (float) EffectiveGrinderConfig.chanceThreePowderPerWeed) {
                result += 2;
            }
        }

        if (result > EffectiveGrinderConfig.maxOutputAmount) {
            result = EffectiveGrinderConfig.maxOutputAmount;
        }

        for (int i = 0; i < 3; i++) {
            inventory.setInventorySlotContents(i, ItemStack.EMPTY);
        }

        inventory.setInventorySlotContents(SLOT_OUTPUT, new ItemStack(powderItem, result));

        resetGrindingTag(grinderStack);
        GrinderInventoryUtils.saveInventoryToStack(grinderStack, inventory);
    }

    private static boolean isAllowedStatic(ItemStack stack) {
        if (stack.isEmpty()) {
            return false;
        }

        if (EffectiveGrinderConfig.allowedInputItems == null || EffectiveGrinderConfig.allowedInputItems.length == 0) {
            return !EffectiveGrinderConfig.strictWhitelist;
        }

        for (String entry : EffectiveGrinderConfig.allowedInputItems) {
            if (entry == null) {
                continue;
            }

            String trimmed = entry.trim();
            if (trimmed.isEmpty()) {
                continue;
            }

            Item allowedItem = ForgeRegistries.ITEMS.getValue(new ResourceLocation(trimmed));
            if (allowedItem != null && stack.getItem() == allowedItem) {
                return true;
            }
        }

        return false;
    }

    private static void resetGrindingTag(ItemStack grinderStack) {
        if (!grinderStack.hasTagCompound()) {
            return;
        }

        NBTTagCompound tag = grinderStack.getTagCompound();
        tag.setBoolean("Grinding", false);
        tag.setInteger("GrindTimeRemaining", 0);
        tag.setInteger("GrindTimeTotal", 0);
    }

    @Override
    public boolean canInteractWith(EntityPlayer playerIn) {
        return !this.grinderStack.isEmpty();
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer playerIn, int index) {
        if (isGrinding()) {
            return ItemStack.EMPTY;
        }

        ItemStack itemstack = ItemStack.EMPTY;
        Slot slot = this.inventorySlots.get(index);

        if (slot != null && slot.getHasStack()) {
            ItemStack stackInSlot = slot.getStack();
            itemstack = stackInSlot.copy();

            if (index < GRINDER_SLOT_COUNT) {
                if (!this.mergeItemStack(stackInSlot, HOTBAR_START, HOTBAR_END, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (index >= HOTBAR_START && index < HOTBAR_END) {
                if (!this.mergeItemStack(stackInSlot, SLOT_INPUT_1, SLOT_OUTPUT, false)) {
                    return ItemStack.EMPTY;
                }
            } else {
                return ItemStack.EMPTY;
            }

            if (stackInSlot.isEmpty()) {
                slot.putStack(ItemStack.EMPTY);
            } else {
                slot.onSlotChanged();
            }

            if (stackInSlot.getCount() == itemstack.getCount()) {
                return ItemStack.EMPTY;
            }

            slot.onTake(playerIn, stackInSlot);
            saveInventoryToStack();
        }

        return itemstack;
    }

    @Override
    public void onContainerClosed(EntityPlayer playerIn) {
        super.onContainerClosed(playerIn);
        saveInventoryToStack();
    }

    @Override
    public void detectAndSendChanges() {
        saveInventoryToStack();
        refreshInventoryFromStack();
        super.detectAndSendChanges();
    }
}
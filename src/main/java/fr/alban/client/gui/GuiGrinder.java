package fr.alban.client.gui;

import fr.alban.common.ModNetwork;
import fr.alban.common.config.EffectiveGrinderConfig;
import fr.alban.common.gui.ContainerGrinder;
import fr.alban.common.network.PacketGrindWeed;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

import java.io.IOException;

public class GuiGrinder extends GuiContainer {

    private static final ResourceLocation GUI_TEXTURE =
            new ResourceLocation("alban", "textures/gui/grinder.png");

    private static final ResourceLocation BUTTON_TEXTURE =
            new ResourceLocation("alban", "textures/gui/grind_button.png");

    private static final int BUTTON_WIDTH = 32;
    private static final int BUTTON_HEIGHT = 32;

    public GuiGrinder(InventoryPlayer playerInventory, ItemStack grinderStack) {
        super(new ContainerGrinder(playerInventory, grinderStack));
        this.xSize = 176;
        this.ySize = 166;
    }

    private static int getButtonX() {
        return EffectiveGrinderConfig.buttonX;
    }

    private static int getButtonY() {
        return EffectiveGrinderConfig.buttonY;
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);

        int guiLeft = (this.width - this.xSize) / 2 + EffectiveGrinderConfig.guiXOffset;
        int guiTop = (this.height - this.ySize) / 2 + EffectiveGrinderConfig.guiYOffset;

        // Fond du GUI
        this.mc.getTextureManager().bindTexture(GUI_TEXTURE);
        drawModalRectWithCustomSizedTexture(guiLeft, guiTop, 0, 0, this.xSize, this.ySize, 176, 166);

        // Bouton custom
        this.mc.getTextureManager().bindTexture(BUTTON_TEXTURE);
        drawModalRectWithCustomSizedTexture(
                guiLeft + getButtonX(),
                guiTop + getButtonY(),
                0,
                0,
                BUTTON_WIDTH,
                BUTTON_HEIGHT,
                BUTTON_WIDTH,
                BUTTON_HEIGHT
        );
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        super.mouseClicked(mouseX, mouseY, mouseButton);

        int guiLeft = (this.width - this.xSize) / 2 + EffectiveGrinderConfig.guiXOffset;
        int guiTop = (this.height - this.ySize) / 2 + EffectiveGrinderConfig.guiYOffset;

        int buttonLeft = guiLeft + getButtonX();
        int buttonTop = guiTop + getButtonY();

        boolean clickedButton =
                mouseButton == 0 &&
                        mouseX >= buttonLeft &&
                        mouseX < buttonLeft + BUTTON_WIDTH &&
                        mouseY >= buttonTop &&
                        mouseY < buttonTop + BUTTON_HEIGHT;

        if (clickedButton) {
            ModNetwork.INSTANCE.sendToServer(new PacketGrindWeed());
        }
    }
}
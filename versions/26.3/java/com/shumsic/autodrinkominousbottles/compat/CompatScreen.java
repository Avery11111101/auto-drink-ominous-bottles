package com.shumsic.autodrinkominousbottles.compat;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * 螢幕渲染相容基底類別（Minecraft 26.1.x - 26.3）。
 */
public abstract class CompatScreen extends Screen {
    protected CompatScreen(Component title) {
        super(title);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor guiGraphicsExtractor, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(guiGraphicsExtractor, mouseX, mouseY, partialTick);
        extractCompatRenderState(guiGraphicsExtractor);
    }

    protected abstract void extractCompatRenderState(GuiGraphicsExtractor guiGraphicsExtractor);
}

package com.shumsic.autodrinkominousbottles.compat;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * 螢幕渲染相容基底類別（Minecraft 26.4+）。
 */
public abstract class CompatScreen extends Screen {
    protected CompatScreen(Component title) {
        super(title);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor guiGraphicsExtractor) {
        super.extractRenderState(guiGraphicsExtractor);
        extractCompatRenderState(guiGraphicsExtractor);
    }

    protected abstract void extractCompatRenderState(GuiGraphicsExtractor guiGraphicsExtractor);
}

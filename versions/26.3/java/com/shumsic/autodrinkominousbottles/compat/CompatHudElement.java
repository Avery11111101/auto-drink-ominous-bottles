package com.shumsic.autodrinkominousbottles.compat;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/**
 * HUD 元素渲染相容基底類別（Minecraft 26.1.x - 26.3）。
 */
public abstract class CompatHudElement implements HudElement {
    @Override
    public void extractRenderState(GuiGraphicsExtractor guiGraphicsExtractor, DeltaTracker deltaTracker) {
        extractCompatRenderState(guiGraphicsExtractor);
    }

    protected abstract void extractCompatRenderState(GuiGraphicsExtractor guiGraphicsExtractor);
}

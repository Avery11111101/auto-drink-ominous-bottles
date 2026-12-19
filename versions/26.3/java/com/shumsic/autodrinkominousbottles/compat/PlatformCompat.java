package com.shumsic.autodrinkominousbottles.compat;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.BossHealthOverlay;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;

/**
 * Minecraft 26.3 版本相容層。
 */
public final class PlatformCompat {
    private PlatformCompat() {
    }

    public static InputConstants.Type keyboardInputType() {
        return InputConstants.Type.KEYBOARD;
    }

    public static boolean isLeftClick(int button) {
        return button == InputConstants.MOUSE_BUTTON_LEFT || button == 0;
    }

    public static void setScreen(Minecraft client, Screen screen) {
        if (client != null && client.gui != null) {
            client.gui.setScreen(screen);
        }
    }

    public static BossHealthOverlay getBossOverlay(Minecraft client) {
        if (client == null || client.gui == null || client.gui.hud == null) {
            return null;
        }
        return client.gui.hud.getBossOverlay();
    }

    public static boolean isHudHidden(Minecraft client) {
        return client == null || client.gui == null || client.gui.hud == null || client.gui.hud.isHidden();
    }

    public static void playUiSound(Minecraft client, Holder<SoundEvent> sound, float pitch, float volume) {
        client.getSoundManager().play(SimpleSoundInstance.forUI(sound.value(), pitch, volume));
    }
}

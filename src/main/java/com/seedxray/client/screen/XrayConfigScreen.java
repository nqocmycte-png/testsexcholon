package com.seedxray.client.screen;

import com.seedxray.client.input.KeybindManager;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.util.InputUtil;

public final class XrayConfigScreen extends XrayConfigScreenBase {
    public XrayConfigScreen(KeybindManager keybindManager) {
        super(keybindManager);
    }

    @Override
    public boolean keyPressed(KeyInput keyInput) {
        return handleKeyPressed(keyInput.key(), InputUtil.fromKeyCode(keyInput)) || super.keyPressed(keyInput);
    }
}

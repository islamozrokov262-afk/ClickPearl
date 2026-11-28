package ru.middleclick;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class MiddleClickMod implements ClientModInitializer {
    public static KeyBinding pearlKey;
    public static KeyBinding friendKey;

    @Override
    public void onInitializeClient() {
        // В 1.21.11 создаем объект Category вместо обычной строки
        KeyBinding.Category category = KeyBinding.Category.create(Identifier.of("middleclick", "main"));

        pearlKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.middleclick.pearl",
                InputUtil.Type.MOUSE,
                GLFW.GLFW_MOUSE_BUTTON_MIDDLE,
                category
        ));

        friendKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.middleclick.friend",
                InputUtil.Type.MOUSE,
                GLFW.GLFW_MOUSE_BUTTON_MIDDLE,
                category
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;

            // Обработка тика для перла (чтобы не кикало)
            PearlManager.onTick();

            while (pearlKey.wasPressed()) {
                PearlManager.requestPearl();
            }

            while (friendKey.wasPressed()) {
                FriendManager.onKeyPressed();
            }
        });
    }
}

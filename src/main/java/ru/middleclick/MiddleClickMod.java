package ru.middleclick;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class MiddleClickMod implements ClientModInitializer {
    public static KeyBinding pearlKey;
    public static KeyBinding friendKey;

    @Override
    public void onInitializeClient() {
        // Регистрируем кнопки в настройках (по умолчанию средняя кнопка мыши)
        pearlKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.middleclick.pearl",
                InputUtil.Type.MOUSE,
                GLFW.GLFW_MOUSE_BUTTON_MIDDLE,
                "category.middleclick"
        ));

        friendKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.middleclick.friend",
                InputUtil.Type.MOUSE,
                GLFW.GLFW_MOUSE_BUTTON_MIDDLE,
                "category.middleclick"
        ));

        // Слушаем нажатия каждый тик
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;

            // Обработка кнопки "Бросить перл"
            while (pearlKey.wasPressed()) {
                PearlManager.requestPearl();
            }

            // Обработка кнопки "Добавить в друзья"
            while (friendKey.wasPressed()) {
                FriendManager.onKeyPressed();
            }
        });
    }
}

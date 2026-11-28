package ru.middleclick;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.mob.SlimeEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.hit.EntityHitResult;

import java.util.HashSet;
import java.util.Set;

public class FriendManager {
    // В чистом моде друзья хранятся в памяти (сбрасываются при перезапуске)
    public static final Set<String> FRIENDS = new HashSet<>();

    public static void onKeyPressed() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.currentScreen != null) return;

        // Получаем сущность, на которую смотрит игрок (рейкаст)
        if (!(mc.crosshairTarget instanceof EntityHitResult hit)) {
            return;
        }

        if (hit.getEntity() instanceof PlayerEntity player) {
            String name = player.getName().getString();
            toggleFriend(name);
        } else if (hit.getEntity() instanceof SlimeEntity) {
            mc.player.sendMessage(Text.literal("Слизней нельзя добавить в друзья!").formatted(Formatting.RED), true);
        }
    }

    private static void toggleFriend(String name) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;

        String colored = Formatting.RED + name + Formatting.RESET;

        if (FRIENDS.contains(name)) {
            FRIENDS.remove(name);
            mc.player.sendMessage(Text.literal("Игрок " + colored + " удален из друзей."), true);
        } else {
            FRIENDS.add(name);
            mc.player.sendMessage(Text.literal("Игрок " + colored + " добавлен в друзья!"), true);
        }
    }
}

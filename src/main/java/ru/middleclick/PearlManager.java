package ru.middleclick;

import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public class PearlManager {
    private static int delayTicks = 0;
    private static int targetSlot = -1;
    private static int originalSlot = -1;

    public static void requestPearl() {
        if (delayTicks > 0) return;

        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.currentScreen != null) return;

        // 1. Оффхенд
        if (mc.player.getOffHandStack().isOf(Items.ENDER_PEARL)) {
            throwPearl(Hand.OFF_HAND);
            delayTicks = 10;
            return;
        }

        // 2. Хотбар
        for (int i = 0; i < 9; i++) {
            if (mc.player.getInventory().getStack(i).isOf(Items.ENDER_PEARL)) {
                originalSlot = mc.player.getInventory().getSelectedSlot();
                targetSlot = i;
                
                mc.player.getInventory().setSelectedSlot(targetSlot);
                
                // Задержка в 2 тика для обхода Grim
                delayTicks = -2; 
                return;
            }
        }
    }

    public static void onTick() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;

        if (delayTicks < 0) {
            delayTicks++;
            if (delayTicks == 0) {
                throwPearl(Hand.MAIN_HAND);
                delayTicks = 2; // Кулдаун
            }
        } else if (delayTicks > 0) {
            delayTicks--;
            if (delayTicks == 0 && targetSlot != -1 && originalSlot != -1) {
                mc.player.getInventory().setSelectedSlot(originalSlot);
                targetSlot = -1;
                originalSlot = -1;
            }
        }
    }

    private static void throwPearl(Hand hand) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.interactionManager != null) {
            mc.interactionManager.interactItem(mc.player, hand);
            mc.player.swingHand(hand);
        }
    }
}

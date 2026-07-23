package CCPCT.betterstackcount.util;

import CCPCT.betterstackcount.config.ModConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;


public class Chat {
    public static <T> void debug(T message) {
        if (ModConfig.debug.get()) {
            Minecraft client = Minecraft.getInstance();
            if (client.player != null) {
                client.player.displayClientMessage(Component.literal("§7[Debug]§r " + message), false);
            }
        }
    }
}

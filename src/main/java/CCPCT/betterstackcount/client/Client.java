package CCPCT.betterstackcount.client;

import CCPCT.betterstackcount.config.ModConfig;
import net.minecraft.client.gui.Font;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig.Type;

@Mod(value = Client.MODID, dist = Dist.CLIENT)
public class Client {
    public static final String MODID = "betterstackcount";

    private static Font customFont;

    public Client(ModContainer container) {
        container.registerConfig(Type.CLIENT, ModConfig.SPEC);
    }
}

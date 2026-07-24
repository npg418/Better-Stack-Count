package CCPCT.betterstackcount.client;

import CCPCT.betterstackcount.config.ModConfig;
import net.minecraft.client.gui.Font;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig.Type;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = "betterstackcount", dist = Dist.CLIENT)
public class Client {
    private static Font customFont;

    public Client(ModContainer container) {
        container.registerConfig(Type.CLIENT, ModConfig.SPEC);
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }
}

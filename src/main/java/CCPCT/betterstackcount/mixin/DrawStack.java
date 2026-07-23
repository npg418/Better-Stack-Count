package CCPCT.betterstackcount.mixin;

import CCPCT.betterstackcount.config.ModConfig;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import javax.annotation.Nullable;

@Mixin(GuiGraphics.class)
public abstract class DrawStack {
    @Shadow
    @Final
    private PoseStack pose;

    @Shadow
    public abstract int drawString(Font font, @Nullable String text, int x, int y, int color, boolean dropShadow);

    @Shadow
    public abstract void fill(int x1, int y1, int x2, int y2, int color);


    @Inject(method = "renderItemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V", at = @At("HEAD"), cancellable = true)
    private void onDrawText(Font font, ItemStack stack, int x, int y,
                            @Nullable String stackCountText, CallbackInfo ci) {
        if (!ModConfig.enableMod.get()) return;
        if (ModConfig.fontHeight.get() <= 5 || // font too small
                !(stack.getCount() == 1 && stack.getMaxDamage() > 0 && ModConfig.showToolDurability.get() && stack.getDamageValue() != 0) && // tool/armour
                        (stack.getCount() <= 1 && stackCountText == null)) { // no getCount available
            ci.cancel();
            return;
        }

        String string;
        if (stack.getCount() == 1) {
            int durability = stack.getMaxDamage() - stack.getDamageValue();
            if (ModConfig.toolDurabilityPercentage.get()) string = 100 * durability / stack.getMaxDamage() + "%";

            else {
                string = switch ((int) Math.floor(Math.log10(durability))) {
                    case 3, 4, 5 -> (int) (durability * 0.001) + "k";
                    case 6, 7, 8 -> (int) (durability * 0.000001) + "M";
                    default -> String.valueOf(durability);
                };
            }
        } else string = stackCountText == null ? String.valueOf(stack.getCount()) : stackCountText;

        this.pose.pushPose();

        ModConfig.Position position = ModConfig.position.get();
        if (position == ModConfig.Position.TOP_RIGHT || position == ModConfig.Position.BOTTOM_RIGHT) {
            x += 17 - font.width(string) * ModConfig.fontHeight.get() / 100;
        }
        if (position == ModConfig.Position.BOTTOM_LEFT || position == ModConfig.Position.BOTTOM_RIGHT) {
            y += 18 - font.lineHeight * ModConfig.fontHeight.get() / 100;
        }

        this.pose.translate(x, y, 0);
        this.pose.scale(ModConfig.fontHeight.get() / 100f, ModConfig.fontHeight.get() / 100f, 1);

        if (ModConfig.background.get()) {
            this.fill(-1, -1, font.width(string), font.lineHeight - 1, ModConfig.hexColour2Int(ModConfig.bgColour.get()));
            this.pose.translate(0, 0, 0);
        }

        this.drawString(font, string, 0, 0, ModConfig.hexColour2Int(ModConfig.colour.get()), !ModConfig.background.get());

        this.pose.popPose();
        ci.cancel();
    }
}


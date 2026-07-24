package CCPCT.betterstackcount.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public class ModConfig {
    public enum Position {
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_LEFT,
        BOTTOM_RIGHT
    }

    public static final ModConfigSpec.BooleanValue enableMod;
    public static final ModConfigSpec.BooleanValue debug;

    public static final ModConfigSpec.IntValue fontHeight;
    public static final ModConfigSpec.ConfigValue<String> colour;
    public static final ModConfigSpec.ConfigValue<String> font;
    public static final ModConfigSpec.EnumValue<Position> position;
    public static final ModConfigSpec.BooleanValue showToolDurability;
    public static final ModConfigSpec.BooleanValue toolDurabilityPercentage;

    public static final ModConfigSpec.BooleanValue background;
    public static final ModConfigSpec.ConfigValue<String> bgColour;

    public static final ModConfigSpec SPEC;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        builder.translation("betterstackcount.config.category.general")
                .push("general");
        {
            enableMod = builder
                    .comment("false to disable mod")
                    .translation("betterstackcount.config.general.enable_mod")
                    .define("enableMod", true);
            debug = builder
                    .comment("get debug chat for dev. Not recommended for normal use")
                    .translation("betterstackcount.config.general.debug")
                    .define("debug", false);
        }
        builder.pop();

        builder.translation("betterstackcount.config.category.screen")
                .push("screen");
        {
            fontHeight = builder
                    .comment("% of original size. 100=original, 0 to disable showing count")
                    .translation("betterstackcount.config.screen.font_height")
                    .defineInRange("fontHeight", 100, 0, 100);
            colour = builder
                    .comment("both ARGB and RGB acceptable")
                    .translation("betterstackcount.config.screen.colour")
                    .define("colour", "#FFFFFFFF", obj -> obj instanceof String s && isValidHexColour(s));
            font = builder
                    .comment("Use a font (.ttf) from texture pack.\nLeave empty to disable")
                    .translation("betterstackcount.config.screen.font")
                    .define("font", "");
            position = builder
                    .comment("Select one option\n(Bottom Right is default)")
                    .translation("betterstackcount.config.screen.position")
                    .defineEnum("position", Position.BOTTOM_RIGHT);
            showToolDurability = builder
                    .comment("when tools/ armour has stack count 1 and durability\ntoggle this to show its durability")
                    .translation("betterstackcount.config.screen.show_tool_durability")
                    .define("showToolDurability", false);
            toolDurabilityPercentage = builder
                    .comment("if enabled, stackcount will show percentage of item instead of the actual durability")
                    .translation("betterstackcount.config.screen.tool_durability_percentage")
                    .define("toolDurabilityPercentage", false);
            background = builder
                    .translation("betterstackcount.config.screen.background")
                    .define("background", false);
            bgColour = builder
                    .comment("both ARGB and RGB acceptable")
                    .translation("betterstackcount.config.screen.bg_colour")
                    .define("bgColour", "#50000000", obj -> obj instanceof String s && isValidHexColour(s));
        }
        builder.pop();

        SPEC = builder.build();
    }

    private static boolean isValidHexColour(String s) {
        return s.matches("#[0-9a-fA-F]{6}") || s.matches("#[0-9a-fA-F]{8}");
    }

    public static int hexColour2Int(String s) {
        if (!isValidHexColour(s))
            throw new IllegalArgumentException("String \"" + s + "\" is not valid hex colour");

        String colorStr = s.substring(1);
        if (colorStr.length() == 6) {
            return 0xFF000000 | Integer.parseUnsignedInt(colorStr, 16);
        }
        return Integer.parseUnsignedInt(colorStr, 16);
    }
}

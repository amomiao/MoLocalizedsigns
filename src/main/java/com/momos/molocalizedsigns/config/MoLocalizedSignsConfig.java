package com.momos.molocalizedsigns.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class MoLocalizedSignsConfig {

    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.BooleanValue ENABLED;
    public static final ModConfigSpec.ConfigValue<String> PREFIX;
    public static final ModConfigSpec.ConfigValue<String> SUFFIX;
    public static final ModConfigSpec.ConfigValue<String> KEY_PREFIX;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        builder.comment(
                "MoLocalizedSigns configuration",
                "Configuration for localized sign text."
        ).push("sign");

        ENABLED = builder
                .comment(
                        "Whether localized signs are enabled.",
                        "If disabled, signs will be rendered normally."
                )
                .define("enabled", true);

        PREFIX = builder
                .comment(
                        "Text prefix used to identify a localized key.",
                        "Example: <t.mo.e>"
                )
                .define("prefix", "<");

        SUFFIX = builder
                .comment(
                        "Text suffix used to identify a localized key.",
                        "Example: <t.mo.e>"
                )
                .define("suffix", ">");

        KEY_PREFIX = builder
                .comment(
                        "Required prefix of the localization key.",
                        "Example: t.mo.e"
                )
                .define("key_prefix", "t.");

        builder.pop();

        SPEC = builder.build();
    }

    private MoLocalizedSignsConfig() {
    }
}
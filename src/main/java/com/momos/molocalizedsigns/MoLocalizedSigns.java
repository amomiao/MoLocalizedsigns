package com.momos.molocalizedsigns;

import com.momos.molocalizedsigns.config.MoLocalizedSignsConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;

@Mod(MoLocalizedSigns.MOD_ID)
public class MoLocalizedSigns {

    public static final String MOD_ID = "molocalizedsigns";

    public MoLocalizedSigns(ModContainer modContainer) {
        modContainer.registerConfig(
                ModConfig.Type.CLIENT,
                MoLocalizedSignsConfig.SPEC
        );
    }
}
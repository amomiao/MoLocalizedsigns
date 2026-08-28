package com.momos.molocalizedsigns.mixin;

import com.momos.molocalizedsigns.client.SignLocalization;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.level.block.entity.SignText;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.function.Function;

@Mixin(targets = "net.minecraft.client.renderer.blockentity.SignRenderer")
public class SignRendererMixin {

    @Redirect(
            method = "renderSignText",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/block/entity/SignText;getRenderMessages(ZLjava/util/function/Function;)[Lnet/minecraft/util/FormattedCharSequence;"
            )
    )
    private FormattedCharSequence[] moLocalizedSigns$renderLocalizedText(
            SignText signText,
            boolean renderMessagesFiltered,
            Function<Component, FormattedCharSequence> formatter
    ) {
        return signText.getRenderMessages(
                renderMessagesFiltered,
                component -> {
                    Component localized = SignLocalization.tryLocalize(component);

                    if (localized != null) {
                        component = localized;
                    }

                    return formatter.apply(component);
                }
        );
    }
}
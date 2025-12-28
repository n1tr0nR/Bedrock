package dev.rr.bedrock.backend.item;

import dev.rr.bedrock.backend.init.ModItems;
import dev.rr.bedrock.backend.item.registrar.TooltipAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.text.Text;

public class DefaultTooltips {
    public static void initTooltips() {
        TooltipAccess.register(ModItems.WOODEN_PICKAXE).forTooltip((stack, tooltip) -> {
            String text = Text.translatable("tooltip.bedrock.wooden_pickaxe").getString();

            TooltipAccess.wrapped(
                    tooltip,
                    text,
                    30
            );
        });
    }
}
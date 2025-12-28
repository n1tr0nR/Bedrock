package dev.rr.bedrock;

import dev.rr.bedrock.backend.init.ModDataComponentTypes;
import dev.rr.bedrock.backend.init.ModStackers;
import dev.rr.bedrock.backend.init.ModItems;
import dev.rr.bedrock.backend.item.DefaultTooltips;
import dev.rr.bedrock.backend.item.registrar.TooltipAccess;
import dev.rr.bedrock.backend.stacked.StackerHelper;
import dev.rr.bedrock.backend.stacked.StackerInfluence;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.function.Consumer;

public class Bedrock implements ModInitializer {
	public static final String MOD_ID = "bedrock";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		//Init
		ModStackers.init();
		ModItems.init();
		ModDataComponentTypes.init();


		//Stacker
		StackerInfluence.registerDefaults();

		//Tooltip for items

		DefaultTooltips.initTooltips();

		ItemTooltipCallback.EVENT.register((itemStack, tooltipContext, tooltipType, list) -> {
			if (!list.isEmpty()) {
				list.subList(1, list.size()).clear();
			}

			//Tool
			StackerHelper.addTooltipFromStack(itemStack, list);

			//Tooltip
			if (TooltipAccess.hasTooltip(itemStack.getItem())){
				TooltipAccess.buildTooltip(itemStack, list);
			}
		});
	}
}
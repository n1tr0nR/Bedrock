package dev.rr.bedrock.backend.init;

import dev.rr.bedrock.Bedrock;
import dev.rr.bedrock.backend.item.component.ItemStackerComponent;
import dev.rr.bedrock.backend.stacked.StackerModifiersInstance;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifierSlot;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import java.util.List;

public class ModItems {
    public static void init(){}
    public static final Item WOODEN_PICKAXE = register("wooden_pickaxe", new Item(new Item.Settings().component(ModDataComponentTypes.STACKS, new ItemStackerComponent(
            new StackerModifiersInstance(
                    List.of(
                            new StackerModifiersInstance.StackerModifier(
                                    ModStackers.PHYSICAL_DAMAGE_ID, 18, StackerModifiersInstance.StackerModifier.Operation.LEVEL_BETWEENER
                            ),
                            new StackerModifiersInstance.StackerModifier(
                                    ModStackers.ATTACK_COOLDOWN_ID, 8, StackerModifiersInstance.StackerModifier.Operation.ADD_HIDDEN
                            ),
                            new StackerModifiersInstance.StackerModifier(
                                    ModStackers.MINING_DAMAGE_ID, 15, StackerModifiersInstance.StackerModifier.Operation.ADD
                            )
                    ))
            )).component(DataComponentTypes.MAX_DAMAGE, 200).maxCount(1)
            .component(ModDataComponentTypes.MAX_LEVEL, 5).component(ModDataComponentTypes.LEVEL, 1)
    ));

    public static Item register(String id, Item item){
        return Registry.register(Registries.ITEM, Identifier.of(Bedrock.MOD_ID, id), item);
    }
}

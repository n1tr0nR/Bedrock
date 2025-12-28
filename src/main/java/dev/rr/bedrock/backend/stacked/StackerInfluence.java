package dev.rr.bedrock.backend.stacked;

import dev.rr.bedrock.backend.init.ModDataComponentTypes;
import dev.rr.bedrock.backend.init.ModStackers;
import dev.rr.bedrock.backend.item.component.ItemStackerComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StackerInfluence {
    public static void registerDefaults(){
        addDefaultForPlayers(ModStackers.MINING_DAMAGE);
        addDefaultForPlayers(ModStackers.ATTACK_COOLDOWN);
        addDefaultForPlayers(ModStackers.PHYSICAL_DAMAGE);
    }

    private static final Map<Identifier, RegistryEntry<Stacker>> DEFAULT = new HashMap<>();

    public static void addDefaultForPlayers(RegistryEntry<Stacker> stacker){
        DEFAULT.put(stacker.value().id(), stacker);
    }

    public static List<RegistryEntry<Stacker>> getDefault() {
        List<RegistryEntry<Stacker>> list = new ArrayList<>();
        for (Identifier entry : DEFAULT.keySet()){
            list.add(DEFAULT.get(entry));
        }
        return list;
    }

    public static double getAllValue(PlayerEntity player, Identifier id){
        double value = 0;
        RegistryEntry<Stacker> defStack = DEFAULT.get(id);
        if (defStack != null) {
            value = defStack.value().defaultValue();
        }

        ItemStack stack = player.getMainHandStack();
        ItemStackerComponent component = stack.get(ModDataComponentTypes.STACKS);

        if (component != null) {
            for (StackerModifiersInstance.StackerModifier modifier :
                    component.instance().modifiers()) {

                if (!modifier.idMatches(id)) continue;

                value += modifier.amount();
            }
        }

        return value;
    }
}

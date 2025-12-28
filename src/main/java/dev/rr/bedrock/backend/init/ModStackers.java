package dev.rr.bedrock.backend.init;

import dev.rr.bedrock.Bedrock;
import dev.rr.bedrock.backend.stacked.Stacker;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

public class ModStackers {
    //Register
    public static void init(){
    }

    public static final Identifier MINING_DAMAGE_ID = Identifier.of(Bedrock.MOD_ID, "mining_damage");
    public static final RegistryEntry<Stacker> MINING_DAMAGE = register("mining_damage",
            new Stacker(MINING_DAMAGE_ID, 1.0));

    public static final Identifier PHYSICAL_DAMAGE_ID = Identifier.of(Bedrock.MOD_ID, "physical_damage");
    public static final RegistryEntry<Stacker> PHYSICAL_DAMAGE = register("physical_damage",
            new Stacker(PHYSICAL_DAMAGE_ID, 1.0));

    public static final Identifier ATTACK_COOLDOWN_ID = Identifier.of(Bedrock.MOD_ID, "attack_cooldown");
    public static final RegistryEntry<Stacker> ATTACK_COOLDOWN = register("attack_cooldown",
            new Stacker(ATTACK_COOLDOWN_ID, 6.6));

    public static RegistryEntry<Stacker> register(String id, Stacker stacker){
        return RegistryEntry.of(
                Registry.register(ModRegistries.STACKERS, Identifier.of(Bedrock.MOD_ID, id), stacker)
        );
    }
}

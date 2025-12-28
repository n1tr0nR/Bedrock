package dev.rr.bedrock.backend.init;

import com.mojang.serialization.Lifecycle;
import dev.rr.bedrock.Bedrock;
import dev.rr.bedrock.backend.stacked.Stacker;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.SimpleRegistry;
import net.minecraft.util.Identifier;

public class ModRegistries {
    public static final RegistryKey<Registry<Stacker>> STACKER_KEY =
            RegistryKey.ofRegistry(Identifier.of(Bedrock.MOD_ID, "stacker"));
    public static final SimpleRegistry<Stacker> STACKERS =
            new SimpleRegistry<>(STACKER_KEY, Lifecycle.experimental());
}

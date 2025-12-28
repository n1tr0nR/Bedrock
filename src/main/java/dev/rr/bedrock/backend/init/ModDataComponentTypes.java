package dev.rr.bedrock.backend.init;

import com.mojang.serialization.Codec;
import dev.rr.bedrock.Bedrock;
import dev.rr.bedrock.backend.item.component.ItemStackerComponent;
import net.minecraft.component.ComponentType;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import java.util.function.UnaryOperator;

public class ModDataComponentTypes {
    public static void init() {}

    public static final ComponentType<ItemStackerComponent> STACKS =
            registerComponent("stacks", (builder) ->
                    builder.codec(ItemStackerComponent.CODEC));

    public static final ComponentType<Integer> LEVEL =
            registerComponent("level", builder -> builder.codec(Codec.INT).packetCodec(PacketCodecs.INTEGER));
    public static final ComponentType<Integer> MAX_LEVEL =
            registerComponent("max_level", builder -> builder.codec(Codec.INT).packetCodec(PacketCodecs.INTEGER));

    private static <T> ComponentType<T> registerComponent(String id, UnaryOperator<ComponentType.Builder<T>> builderOperator) {
        return Registry.register(Registries.DATA_COMPONENT_TYPE, Identifier.of(Bedrock.MOD_ID, id), (builderOperator.apply(ComponentType.builder())).build());
    }
}

package dev.rr.bedrock.backend.item.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.rr.bedrock.backend.stacked.StackerModifiersInstance;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;

public record ItemStackerComponent(StackerModifiersInstance instance) {
    public static final Codec<ItemStackerComponent> CODEC = RecordCodecBuilder.create(itemStackerComponentInstance -> itemStackerComponentInstance.group(
            StackerModifiersInstance.CODEC.fieldOf("instance").forGetter(ItemStackerComponent::instance)
    ).apply(itemStackerComponentInstance, ItemStackerComponent::new));
}

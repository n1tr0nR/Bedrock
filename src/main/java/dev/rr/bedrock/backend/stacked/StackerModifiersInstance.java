package dev.rr.bedrock.backend.stacked;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public record StackerModifiersInstance(List<StackerModifier> modifiers) {
    public static final Codec<StackerModifiersInstance> CODEC = RecordCodecBuilder.create(builder ->
            builder.group(
                    StackerModifier.CODEC.listOf().fieldOf("modifiers").forGetter(StackerModifiersInstance::modifiers)
            ).apply(builder, StackerModifiersInstance::new)
    );

    public @Nullable StackerModifier get(Identifier identifier) {
        for (StackerModifier modifier : this.modifiers()) {
            if (modifier.idMatches(identifier)) return modifier;
        }
        return null;
    }

    public record StackerModifier(Identifier id, double amount, Operation operation) {
        public boolean idMatches(Identifier id) {
            return id.equals(this.id);
        }

        @Override
        public @NotNull String toString() {
            return "stacker." + id.getNamespace() + "." + id.getPath();
        }

        public enum Operation {
            ADD,
            SUBTRACT,
            ADD_HIDDEN,
            SUBTRACT_HIDDEN,
            LEVEL_BETWEENER
        }

        public static final Codec<StackerModifier> CODEC = RecordCodecBuilder.create(builder ->
                builder.group(
                        Identifier.CODEC.fieldOf("id").forGetter(StackerModifier::id),
                        Codec.DOUBLE.fieldOf("amount").forGetter(StackerModifier::amount),
                        Codec.STRING.xmap(Operation::valueOf, Operation::name).fieldOf("operation").forGetter(StackerModifier::operation)
                ).apply(builder, StackerModifier::new)
        );
    }
}

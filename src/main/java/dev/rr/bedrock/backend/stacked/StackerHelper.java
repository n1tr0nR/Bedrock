package dev.rr.bedrock.backend.stacked;

import dev.rr.bedrock.backend.init.ModDataComponentTypes;
import dev.rr.bedrock.backend.init.ModRegistries;
import dev.rr.bedrock.backend.init.ModStackers;
import dev.rr.bedrock.backend.item.component.ItemStackerComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

import java.util.List;

public class StackerHelper {
    public static void addTooltipFromStack(ItemStack stack, List<Text> text){
        ItemStackerComponent component = stack.get(ModDataComponentTypes.STACKS);
        if (component != null){
            if (stack.contains(ModDataComponentTypes.LEVEL)){
                int level = stack.getOrDefault(ModDataComponentTypes.LEVEL, 1);
                text.add(Text.translatable("tooltip.bedrock.item_level").append(" " + level).withColor(0xffe749));
            }

            for (StackerModifiersInstance.StackerModifier modifier : component.instance().modifiers()){
                String translateKey = modifier.toString();
                String operation = getSymbolForOperation(modifier.operation());

                //for example "+/ 12 Mining Damage"

                Text fin = Text.literal(
                        modifier.operation().equals(StackerModifiersInstance.StackerModifier.Operation.LEVEL_BETWEENER) ? "" : operation.equals("%") ? "+" : operation
                ).append(
                        (modifier.idMatches(ModStackers.ATTACK_COOLDOWN_ID) ? fitsPerSecond(modifier.amount()) :
                                (modifier.operation().equals(StackerModifiersInstance.StackerModifier.Operation.LEVEL_BETWEENER) ?
                                        trimTrailingDotZero(String.valueOf(modifier.amount() - 1)) + "-"  + trimTrailingDotZero(String.valueOf(modifier.amount() + 1)) :
                                        trimTrailingDotZero(String.valueOf(modifier.amount())))) + " ").append(Text.translatable(translateKey)).withColor(0xffffff);

                text.add(fin);
            }

            text.add(
                    Text.literal((stack.getMaxDamage() - stack.getDamage()) + "/" + stack.getMaxDamage())
            );
        }
    }

    public static String getSymbolForOperation(StackerModifiersInstance.StackerModifier.Operation operation){
        return switch (operation){
            case ADD -> "+";
            case SUBTRACT, LEVEL_BETWEENER -> "-";
            case ADD_HIDDEN, SUBTRACT_HIDDEN -> "";
        };
    }

    public static String trimTrailingDotZero(String value) {
        if (value.endsWith(".0")) {
            return value.substring(0, value.length() - 2);
        }
        return value;
    }

    public static double fitsPerSecond(double ticksPerAction) {
        if (ticksPerAction <= 0) {
            return 0;
        }

        double raw = 20.0 / ticksPerAction;

        return Math.round(raw * 4.0) / 4.0;
    }
}

package dev.rr.bedrock.backend.item.registrar;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.*;

public class TooltipAccess {
    private static final Map<Item, TooltipCallback> MAP = new HashMap<>();

    @FunctionalInterface
    public interface TooltipCallback {
        void apply(ItemStack stack, List<Text> tooltip);
    }

    public static ItemRegister register(Item item) {
        return new ItemRegister(item);
    }

    public static class ItemRegister {
        private final Item item;

        public ItemRegister(Item item) {
            this.item = item;
        }

        public void forTooltip(TooltipCallback callback) {
            MAP.put(item, callback);
        }
    }

    public static void buildTooltip(ItemStack stack, List<Text> tooltip) {
        TooltipCallback callback = MAP.get(stack.getItem());
        if (callback != null) {
            callback.apply(stack, tooltip);
        }
    }

    public static boolean hasTooltip(Item item){
        return MAP.containsKey(item);
    }

    public static void wrapped(
            List<Text> lines,
            String text,
            int maxCharsPerLine
    ) {
        String[] words = text.split(" ");
        StringBuilder currentLine = new StringBuilder();

        for (String word : words) {
            if (currentLine.length() + word.length() + 1 > maxCharsPerLine) {
                lines.add(Text.literal(currentLine.toString())
                        .withColor(0x878787));
                currentLine.setLength(0);
                currentLine.append(word);
            } else {
                if (!currentLine.isEmpty()) {
                    currentLine.append(" ");
                }
                currentLine.append(word);
            }
        }

        if (!currentLine.isEmpty()) {
            lines.add(Text.literal(currentLine.toString())
                    .withColor(0x878787));
        }
    }
}

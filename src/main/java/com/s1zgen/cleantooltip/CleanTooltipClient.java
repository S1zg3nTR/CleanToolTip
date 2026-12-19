package com.s1zgen.cleantooltip;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;

import java.util.Locale;
import java.util.List;

public final class CleanTooltipClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ItemTooltipCallback.EVENT.register((stack, context, type, lines) -> {
            // Remove only the vanilla attribute/stat and technical-information rows.
            // Other lore (including server prices) is intentionally preserved.
            lines.removeIf(line -> shouldHide(line.getString()));
        });
    }

    private static boolean shouldHide(String raw) {
        String text = raw.toLowerCase(Locale.ROOT).replace('\u00a7', ' ').trim();
        return text.contains("when in main hand")
                || text.contains("attack damage")
                || text.contains("attack speed")
                || text.contains("item id")
                || text.contains("rarity")
                || text.contains("durability")
                || text.startsWith("minecraft:")
                || text.equals("source");
    }
}

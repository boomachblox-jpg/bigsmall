package it.bigsmall;

import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;

/**
 * Cambia la taglia del giocatore con l'attributo SCALE (funziona in qualsiasi dimensione,
 * perché è legato al giocatore e non al mondo) e adatta anche portata, passo, salto, ecc.
 */
public final class SizeHelper {
    /** Limiti dell'attributo scale di Minecraft: 0.0625 - 16. */
    public static final float[] LEVELS = {0.0625f, 0.125f, 0.25f, 0.5f, 1f, 2f, 4f, 8f, 16f};
    private static final int NORMAL_INDEX = 4;

    private SizeHelper() {}

    public static float step(Player player, int direction) {
        int current = currentIndex(player);
        int next = direction == 0 ? NORMAL_INDEX : Math.max(0, Math.min(LEVELS.length - 1, current + direction));
        float factor = LEVELS[next];
        apply(player, factor);
        return factor;
    }

    private static int currentIndex(Player player) {
        double scale = player.getAttributeValue(Attributes.SCALE);
        int best = NORMAL_INDEX;
        double bestDiff = Double.MAX_VALUE;
        for (int i = 0; i < LEVELS.length; i++) {
            double diff = Math.abs(LEVELS[i] - scale);
            if (diff < bestDiff) {
                bestDiff = diff;
                best = i;
            }
        }
        return best;
    }

    private static void apply(Player player, float f) {
        double linear = f - 1.0;
        double soft = Math.sqrt(f) - 1.0;
        // la portata non scende sotto il 50% per restare giocabile da piccoli
        double reach = Math.max(f, 0.5f) - 1.0;

        set(player, Attributes.SCALE, "scale", linear);
        set(player, Attributes.BLOCK_INTERACTION_RANGE, "reach_block", reach);
        set(player, Attributes.ENTITY_INTERACTION_RANGE, "reach_entity", reach);
        set(player, Attributes.STEP_HEIGHT, "step_height", soft);
        set(player, Attributes.SAFE_FALL_DISTANCE, "safe_fall", linear);
        set(player, Attributes.MOVEMENT_SPEED, "speed", soft);
        set(player, Attributes.JUMP_STRENGTH, "jump", soft);
    }

    private static void set(Player player, Holder<Attribute> attribute, String name, double amount) {
        AttributeInstance instance = player.getAttribute(attribute);
        if (instance == null) {
            return;
        }
        Identifier id = Identifier.fromNamespaceAndPath(BigSmall.MOD_ID, name);
        instance.removeModifier(id);
        if (Math.abs(amount) > 1.0E-6) {
            instance.addPermanentModifier(new AttributeModifier(id, amount, AttributeModifier.Operation.ADD_MULTIPLIED_BASE));
        }
    }

    public static String format(float f) {
        return f >= 1f ? String.valueOf((int) f) : String.valueOf(f);
    }
}

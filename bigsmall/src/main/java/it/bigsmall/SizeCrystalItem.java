package it.bigsmall;

import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class SizeCrystalItem extends Item {
    /** -1 = rimpicciolisce, +1 = ingrandisce, 0 = torna alla taglia normale */
    private final int direction;

    public SizeCrystalItem(Item.Properties properties, int direction) {
        super(properties);
        this.direction = direction;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (level.isClientSide()) {
            return InteractionResult.SUCCESS;
        }
        float factor = SizeHelper.step(player, direction);
        player.displayClientMessage(Component.literal("Taglia: x" + SizeHelper.format(factor)), true);
        player.getCooldowns().addCooldown(player.getItemInHand(hand), 10);
        return InteractionResult.SUCCESS;
    }
}

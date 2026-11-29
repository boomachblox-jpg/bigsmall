package it.bigsmall;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public final class ModTags {
    /**
     * Blocchi con "buchi" dentro cui un giocatore piccolo non deve poter entrare.
     * Si modifica da data/bigsmall/tags/block/holey_blocks.json (o con un datapack).
     */
    public static final TagKey<Block> HOLEY_BLOCKS =
            TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(BigSmall.MOD_ID, "holey_blocks"));

    private ModTags() {}
}

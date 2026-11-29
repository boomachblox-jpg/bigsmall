package it.bigsmall;

import java.util.function.Function;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

public final class ModItems {
    public static final Item SHRINK_CRYSTAL = register("shrink_crystal", p -> new SizeCrystalItem(p, -1));
    public static final Item GROW_CRYSTAL = register("grow_crystal", p -> new SizeCrystalItem(p, +1));
    public static final Item RESET_CRYSTAL = register("reset_crystal", p -> new SizeCrystalItem(p, 0));

    private static Item register(String name, Function<Item.Properties, Item> factory) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BigSmall.MOD_ID, name));
        return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(new Item.Properties().setId(key).stacksTo(1)));
    }

    public static void init() {
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(entries -> {
            entries.accept(SHRINK_CRYSTAL);
            entries.accept(GROW_CRYSTAL);
            entries.accept(RESET_CRYSTAL);
        });
    }

    private ModItems() {}
}

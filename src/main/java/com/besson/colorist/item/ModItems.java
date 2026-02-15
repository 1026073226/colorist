package com.besson.colorist.item;

import com.besson.colorist.Colorist;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public class ModItems {

    // KubeJS迁移物品
    public static final Item MAGIC_BOOK = register("magic_book", Item::new, new Item.Settings());
    public static final Item MAGIC_PAPER = register("magic_paper", Item::new, new Item.Settings());
    public static final Item MAGIC_CRYSTAL = register("magic_crystal", Item::new, new Item.Settings());
    public static final Item RAINBOW_DYE = register("rainbow_dye", Item::new, new Item.Settings());
    public static final Item GRAYSCALE_DYE = register("grayscale_dye", Item::new, new Item.Settings());
    public static final Item BLEAK_DYE = register("bleak_dye", Item::new, new Item.Settings());
    public static final Item SOIL_DYE = register("soil_dye", Item::new, new Item.Settings());
    public static Item register(String id, Function<Item.Settings, Item> factory, Item.Settings settings) {
        final RegistryKey<Item> registryKey = keyOf(id);
        return Items.register(registryKey, factory, settings);
    }
    private static RegistryKey<Item> keyOf(String id) {
        return RegistryKey.of( RegistryKeys.ITEM, Identifier.of(Colorist.MOD_ID, id) );
    }
    public static void registerModItems() {
        Colorist.LOGGER.info( "Colorist is registering items" );
    }
}

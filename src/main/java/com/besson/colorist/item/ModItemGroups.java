package com.besson.colorist.item;

import com.besson.colorist.Colorist;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
    public static final ItemGroup COLORIST_GROUP = Registry.register(Registries.ITEM_GROUP, Identifier.of(Colorist.MOD_ID, "colorist_group"),
            ItemGroup.create(null, -1)
                    .displayName(Text.translatable("itemGroup.colorist_group"))
                    .icon(() -> new ItemStack(ModItems.MAGIC_BOOK))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.MAGIC_BOOK);
                        entries.add(ModItems.MAGIC_PAPER);
                        entries.add(ModItems.MAGIC_CRYSTAL);
                        entries.add(ModItems.RAINBOW_DYE);
                        entries.add(ModItems.GRAYSCALE_DYE);
                        entries.add(ModItems.BLEAK_DYE);
                        entries.add(ModItems.SOIL_DYE);
                        entries.add(com.besson.colorist.block.ModBlocks.MAGIC_TABLE);
                    })
                    .build()
    );
    public static void registerModItemGroups() {
        Colorist.LOGGER.info( "Colorist is registering item groups" );
    }
}

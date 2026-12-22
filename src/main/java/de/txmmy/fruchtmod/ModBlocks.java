package de.txmmy.fruchtmod;

import java.util.function.Function;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SweetBerryBushBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

public final class ModBlocks {
    public static final Block STRAWBERRY_BUSH = registerBush("strawberry_bush");
    public static final Block RASPBERRY_BUSH = registerBush("raspberry_bush");
    public static final Block BLUEBERRY_BUSH = registerBush("blueberry_bush");

    private ModBlocks() {
    }

    private static Block registerBush(String path) {
        ResourceKey<Block> blockKey = ResourceKey.create(
                Registries.BLOCK,
                Identifier.fromNamespaceAndPath(FruchtMod.MOD_ID, path)
        );
        Block block = new SweetBerryBushBlock(
                BlockBehaviour.Properties.ofFullCopy(Blocks.SWEET_BERRY_BUSH).setId(blockKey)
        );
        Registry.register(BuiltInRegistries.BLOCK, blockKey, block);

        ResourceKey< Item > itemKey = ResourceKey.create(
                Registries.ITEM,
                Identifier.fromNamespaceAndPath(FruchtMod.MOD_ID, path)
        );
        BlockItem blockItem = new BlockItem(
                block,
                new Item.Properties().useBlockDescriptionPrefix().setId(itemKey)
        );
        Registry.register(BuiltInRegistries.ITEM, itemKey, blockItem);
        return block;
    }

    public static void initialize() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.NATURAL_BLOCKS)
                .register(entries -> {
                    entries.accept(STRAWBERRY_BUSH.asItem());
                    entries.accept(RASPBERRY_BUSH.asItem());
                    entries.accept(BLUEBERRY_BUSH.asItem());
                });
    }
}

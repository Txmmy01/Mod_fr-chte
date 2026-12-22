package de.txmmy.fruchtmod;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;

public final class ModItems {
    public static final Item STRAWBERRY = register("strawberry");
    public static final Item RASPBERRY = register("raspberry");
    public static final Item BLUEBERRY = register("blueberry");

    private ModItems() {
    }

    private static Item register(String path) {
        ResourceKey<Item> key = ResourceKey.create(
                Registries.ITEM,
                Identifier.fromNamespaceAndPath(FruchtMod.MOD_ID, path)
        );
        Item item = new Item(new Item.Properties().setId(key));
        return Registry.register(BuiltInRegistries.ITEM, key, item);
    }

    public static void initialize() {
    }
}

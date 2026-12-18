package dev.nimmerland.origins.registry;

import dev.nimmerland.origins.NimmerlandOrigins;
import dev.nimmerland.origins.item.FluidHelmetItem;
import dev.nimmerland.origins.item.UmbrellaItem;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class NOItems {
    public static final DeferredRegister.Items REGISTER = DeferredRegister.createItems(NimmerlandOrigins.MOD_ID);

    public static final DeferredItem<UmbrellaItem> UMBRELLA = REGISTER.register("umbrella",
            () -> new UmbrellaItem(false, new Item.Properties().stacksTo(1)));
    public static final DeferredItem<UmbrellaItem> SOAKED_UMBRELLA = REGISTER.register("soaked_umbrella",
            () -> new UmbrellaItem(true, new Item.Properties().stacksTo(1)));

    public static final DeferredItem<FluidHelmetItem> DIVING_HELMET = REGISTER.register("diving_helmet",
            () -> new FluidHelmetItem(false, new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(9))));
    public static final DeferredItem<FluidHelmetItem> LANDWALKING_HELMET = REGISTER.register("landwalking_helmet",
            () -> new FluidHelmetItem(true, new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(9))));

    public static final DeferredItem<ArmorItem> CHAINMEMBRANE_HELMET = chainmembrane("chainmembrane_helmet", ArmorItem.Type.HELMET);
    public static final DeferredItem<ArmorItem> CHAINMEMBRANE_CHESTPLATE = chainmembrane("chainmembrane_chestplate", ArmorItem.Type.CHESTPLATE);
    public static final DeferredItem<ArmorItem> CHAINMEMBRANE_LEGGINGS = chainmembrane("chainmembrane_leggings", ArmorItem.Type.LEGGINGS);
    public static final DeferredItem<ArmorItem> CHAINMEMBRANE_BOOTS = chainmembrane("chainmembrane_boots", ArmorItem.Type.BOOTS);

    private static DeferredItem<ArmorItem> chainmembrane(String name, ArmorItem.Type type) {
        return REGISTER.register(name, () -> new ArmorItem(NOArmorMaterials.CHAINMEMBRANE, type,
                new Item.Properties().durability(type.getDurability(25))));
    }

    private NOItems() {}
}

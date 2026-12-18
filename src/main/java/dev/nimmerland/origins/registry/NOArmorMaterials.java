package dev.nimmerland.origins.registry;

import dev.nimmerland.origins.NimmerlandOrigins;
import net.minecraft.Util;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.List;

public final class NOArmorMaterials {
    public static final DeferredRegister<ArmorMaterial> REGISTER =
            DeferredRegister.create(Registries.ARMOR_MATERIAL, NimmerlandOrigins.MOD_ID);

    // Values from Origins: Accessibilities: chainmail-level defense.
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> DIVING = REGISTER.register("diving",
            () -> new ArmorMaterial(defense(1, 4, 5, 2), 9, SoundEvents.ARMOR_EQUIP_IRON,
                    () -> Ingredient.of(Items.COPPER_INGOT),
                    List.of(new ArmorMaterial.Layer(NimmerlandOrigins.id("diving"))), 1.0F, 0.0F));

    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> CHAINMEMBRANE = REGISTER.register("chainmembrane",
            () -> new ArmorMaterial(defense(1, 4, 5, 2), 15, SoundEvents.ARMOR_EQUIP_CHAIN,
                    () -> Ingredient.of(Items.PHANTOM_MEMBRANE),
                    List.of(new ArmorMaterial.Layer(NimmerlandOrigins.id("chainmembrane"))), 2.0F, 0.0F));

    private static EnumMap<ArmorItem.Type, Integer> defense(int boots, int legs, int chest, int helmet) {
        return Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
            map.put(ArmorItem.Type.BOOTS, boots);
            map.put(ArmorItem.Type.LEGGINGS, legs);
            map.put(ArmorItem.Type.CHESTPLATE, chest);
            map.put(ArmorItem.Type.HELMET, helmet);
            map.put(ArmorItem.Type.BODY, chest);
        });
    }

    private NOArmorMaterials() {}
}

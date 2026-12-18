package dev.nimmerland.origins;

import com.mojang.logging.LogUtils;
import dev.nimmerland.origins.registry.NOArmorMaterials;
import dev.nimmerland.origins.registry.NODataComponents;
import dev.nimmerland.origins.registry.NOItems;
import net.minecraft.core.cauldron.CauldronInteraction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import org.slf4j.Logger;

@Mod(NimmerlandOrigins.MOD_ID)
public final class NimmerlandOrigins {
    public static final String MOD_ID = "nimmerland_origins";
    public static final Logger LOGGER = LogUtils.getLogger();

    public NimmerlandOrigins(IEventBus modBus, ModContainer container) {
        NODataComponents.REGISTER.register(modBus);
        NOArmorMaterials.REGISTER.register(modBus);
        NOItems.REGISTER.register(modBus);
        container.registerConfig(ModConfig.Type.SERVER, NOConfig.SPEC);
        modBus.addListener(this::commonSetup);
        modBus.addListener(this::buildCreativeTabs);
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            // Washing an umbrella in a water cauldron removes its dye, like leather armor.
            CauldronInteraction.WATER.map().put(NOItems.UMBRELLA.get(), CauldronInteraction.DYED_ITEM);
            CauldronInteraction.WATER.map().put(NOItems.SOAKED_UMBRELLA.get(), CauldronInteraction.DYED_ITEM);
            CauldronInteraction.WATER.map().put(NOItems.DIVING_HELMET.get(), NOItems.DIVING_HELMET.get()::fillFromCauldron);
            CauldronInteraction.EMPTY.map().put(NOItems.LANDWALKING_HELMET.get(), NOItems.LANDWALKING_HELMET.get()::emptyIntoCauldron);
        });
        LOGGER.info("Nimmerland Origins loaded.");
    }

    private void buildCreativeTabs(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(NOItems.UMBRELLA.get());
        } else if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            event.accept(NOItems.DIVING_HELMET.get());
            event.accept(NOItems.LANDWALKING_HELMET.get());
            event.accept(NOItems.CHAINMEMBRANE_HELMET.get());
            event.accept(NOItems.CHAINMEMBRANE_CHESTPLATE.get());
            event.accept(NOItems.CHAINMEMBRANE_LEGGINGS.get());
            event.accept(NOItems.CHAINMEMBRANE_BOOTS.get());
        }
    }
}

package dev.nimmerland.origins.client;

import dev.nimmerland.origins.NimmerlandOrigins;
import dev.nimmerland.origins.item.UmbrellaItem;
import dev.nimmerland.origins.registry.NOItems;
import net.minecraft.util.FastColor;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

@EventBusSubscriber(modid = NimmerlandOrigins.MOD_ID, value = Dist.CLIENT)
public final class NOClient {
    private NOClient() {}

    @SubscribeEvent
    public static void registerItemColors(RegisterColorHandlersEvent.Item event) {
        // Tint 0 = canopy (dyeable), anything else untinted. Soaked umbrellas look a little darker.
        event.register((stack, tint) -> tint == 0 ? FastColor.ARGB32.opaque(UmbrellaItem.color(stack)) : -1,
                NOItems.UMBRELLA.get());
        event.register((stack, tint) -> tint == 0
                        ? FastColor.ARGB32.opaque(FastColor.ARGB32.lerp(0.35F, UmbrellaItem.color(stack), 0x203048))
                        : -1,
                NOItems.SOAKED_UMBRELLA.get());
    }
}

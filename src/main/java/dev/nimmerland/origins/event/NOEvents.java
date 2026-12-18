package dev.nimmerland.origins.event;

import dev.nimmerland.origins.NOConfig;
import dev.nimmerland.origins.NimmerlandOrigins;
import dev.nimmerland.origins.item.FluidHelmetItem;
import dev.nimmerland.origins.registry.NOItems;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.DyedItemColor;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.FinalizeSpawnEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(modid = NimmerlandOrigins.MOD_ID)
public final class NOEvents {
    private NOEvents() {}

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        ItemStack head = event.getEntity().getItemBySlot(EquipmentSlot.HEAD);
        if (head.getItem() instanceof FluidHelmetItem helmet) {
            helmet.wornTick(head, event.getEntity());
        }
    }

    @SubscribeEvent
    public static void onFinalizeSpawn(FinalizeSpawnEvent event) {
        if (!(event.getEntity() instanceof Zombie zombie)) return;
        if (event.getLevel().getDifficulty() != Difficulty.HARD) return;
        if (!zombie.getItemInHand(InteractionHand.OFF_HAND).isEmpty()) return;
        if (zombie.getRandom().nextDouble() >= NOConfig.UMBRELLA_ZOMBIE_CHANCE.get()) return;
        ItemStack umbrella = new ItemStack(NOItems.UMBRELLA.get());
        umbrella.set(DataComponents.DYED_COLOR, new DyedItemColor(zombie.getRandom().nextInt(0xFFFFFF), true));
        zombie.setItemInHand(InteractionHand.OFF_HAND, umbrella);
    }
}

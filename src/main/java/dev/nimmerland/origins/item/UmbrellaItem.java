package dev.nimmerland.origins.item;

import dev.nimmerland.origins.NOConfig;
import dev.nimmerland.origins.registry.NODataComponents;
import dev.nimmerland.origins.registry.NOItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * Umbrella from Origins: Accessibilities. Held in either hand it keeps out rain and sun:
 * the item is in the {@code neoorigins:umbrellas} tag, which NeoOrigins' {@code in_rain} and
 * {@code exposed_to_sun} conditions already honour. Rain slowly soaks it; once soaked it turns
 * into a Soaked Umbrella (not in the tag) that dries back in fair weather, faster in hot biomes.
 */
public class UmbrellaItem extends Item {
    public static final int DEFAULT_COLOR = 0xDCD9C0;
    private static final int BAR_COLOR = Mth.color(0.4F, 0.4F, 1.0F);

    private final boolean soaked;

    public UmbrellaItem(boolean soaked, Properties properties) {
        super(properties);
        this.soaked = soaked;
    }

    public boolean isSoaked() {
        return soaked;
    }

    private static int wetness(ItemStack stack) {
        return stack.getOrDefault(NODataComponents.PROGRESS.get(), 0);
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slot, boolean selected) {
        if (level.isClientSide || entity.tickCount % 20 != 0 || !(entity instanceof LivingEntity living)) return;
        boolean held = living.getMainHandItem() == stack || living.getOffhandItem() == stack;
        if (!held) return;
        int max = NOConfig.UMBRELLA_RAIN_SECONDS.get();
        BlockPos pos = entity.blockPosition();
        boolean raining = level.isRainingAt(pos)
                || level.isRainingAt(BlockPos.containing(pos.getX(), entity.getBoundingBox().maxY, pos.getZ()));
        int wet = wetness(stack);
        if (raining) {
            wet = Math.min(max, wet + 1);
        } else {
            wet = Math.max(0, wet - (level.getBiome(pos).value().getBaseTemperature() > 1.0F ? 2 : 1));
        }
        ItemStack result = stack;
        if (!soaked && wet >= max) {
            result = stack.transmuteCopy(NOItems.SOAKED_UMBRELLA.get(), 1);
        } else if (soaked && wet == 0) {
            result = stack.transmuteCopy(NOItems.UMBRELLA.get(), 1);
        }
        result.set(NODataComponents.PROGRESS.get(), wet);
        if (result != stack) {
            if (living.getMainHandItem() == stack) living.setItemInHand(net.minecraft.world.InteractionHand.MAIN_HAND, result);
            else living.setItemInHand(net.minecraft.world.InteractionHand.OFF_HAND, result);
        }
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return wetness(stack) > 0;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        int max = Math.max(1, NOConfig.SPEC.isLoaded() ? NOConfig.UMBRELLA_RAIN_SECONDS.get() : 600);
        return Math.round(13.0F - wetness(stack) * 13.0F / max);
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return BAR_COLOR;
    }

    @Override
    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
        return slotChanged || !oldStack.is(newStack.getItem());
    }

    public static int color(ItemStack stack) {
        var dyed = stack.get(DataComponents.DYED_COLOR);
        return dyed != null ? dyed.rgb() : DEFAULT_COLOR;
    }
}

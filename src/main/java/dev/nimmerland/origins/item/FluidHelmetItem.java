package dev.nimmerland.origins.item;

import dev.nimmerland.origins.NOConfig;
import dev.nimmerland.origins.registry.NOArmorMaterials;
import dev.nimmerland.origins.registry.NODataComponents;
import dev.nimmerland.origins.registry.NOItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;

/**
 * Diving and Landwalking Helmets from Origins: Accessibilities.
 * <ul>
 *   <li>Diving Helmet (empty): underwater it gives Water Breathing and slowly fills with water,
 *       then becomes a Landwalking Helmet.</li>
 *   <li>Landwalking Helmet (full of water): on land it keeps a water-breathing origin (Merling)
 *       from drying out and slowly drains, then becomes a Diving Helmet.</li>
 * </ul>
 * Fill one instantly from a full water cauldron, or empty a Landwalking Helmet into an empty cauldron.
 * Respiration makes both last longer.
 */
public class FluidHelmetItem extends ArmorItem {
    private final boolean full;

    public FluidHelmetItem(boolean full, Properties properties) {
        super(NOArmorMaterials.DIVING, Type.HELMET, properties);
        this.full = full;
    }

    public boolean isFull() {
        return full;
    }

    /** Called every player tick (end of tick) while this helmet is worn. */
    public void wornTick(ItemStack stack, Player player) {
        Level level = player.level();
        if (level.isClientSide) return;
        boolean eyesInWater = player.isEyeInFluid(FluidTags.WATER);
        if (full && !eyesInWater) {
            // Breathing water from the helmet: keep the air bar topped up so drying-out powers never bite.
            player.setAirSupply(player.getMaxAirSupply());
        }
        if (player.tickCount % 20 != 0) return;
        if (!full && eyesInWater) {
            player.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 30, 0, true, false, true));
        }
        boolean filling = full ? !eyesInWater : eyesInWater;
        int progress = stack.getOrDefault(NODataComponents.PROGRESS.get(), 0);
        progress = filling ? progress + 1 : Math.max(0, progress - 1);
        int base = full ? NOConfig.LANDWALKING_TRANSFORM_SECONDS.get() : NOConfig.DIVING_TRANSFORM_SECONDS.get();
        double limit = base * (1 + respiration(stack, level) * NOConfig.RESPIRATION_MULTIPLIER.get());
        if (progress > limit) {
            player.setItemSlot(EquipmentSlot.HEAD, transform(stack));
        } else {
            stack.set(NODataComponents.PROGRESS.get(), progress);
        }
    }

    private static int respiration(ItemStack stack, Level level) {
        Holder<Enchantment> respiration = level.registryAccess().registryOrThrow(Registries.ENCHANTMENT)
                .getHolderOrThrow(Enchantments.RESPIRATION);
        return EnchantmentHelper.getItemEnchantmentLevel(respiration, stack);
    }

    /** Swap to the other helmet, keeping durability, enchantments and name. Progress restarts. */
    public ItemStack transform(ItemStack stack) {
        ItemStack out = stack.transmuteCopy(full ? NOItems.DIVING_HELMET.get() : NOItems.LANDWALKING_HELMET.get(), 1);
        out.remove(NODataComponents.PROGRESS.get());
        return out;
    }

    /** Water cauldron interaction for the Diving Helmet: a full cauldron fills it. */
    public ItemInteractionResult fillFromCauldron(BlockState state, Level level, BlockPos pos, Player player,
                                                  InteractionHand hand, ItemStack stack) {
        if (state.getValue(LayeredCauldronBlock.LEVEL) != 3) return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        if (!level.isClientSide) {
            player.setItemInHand(hand, transform(stack));
            player.awardStat(Stats.USE_CAULDRON);
            level.setBlockAndUpdate(pos, Blocks.CAULDRON.defaultBlockState());
            level.playSound(null, pos, SoundEvents.BUCKET_FILL, SoundSource.BLOCKS, 1.0F, 1.0F);
            level.gameEvent(player, GameEvent.FLUID_PICKUP, pos);
        }
        return ItemInteractionResult.sidedSuccess(level.isClientSide);
    }

    /** Empty cauldron interaction for the Landwalking Helmet: pour its water into the cauldron. */
    public ItemInteractionResult emptyIntoCauldron(BlockState state, Level level, BlockPos pos, Player player,
                                                   InteractionHand hand, ItemStack stack) {
        if (!level.isClientSide) {
            player.setItemInHand(hand, transform(stack));
            player.awardStat(Stats.FILL_CAULDRON);
            level.setBlockAndUpdate(pos, Blocks.WATER_CAULDRON.defaultBlockState().setValue(LayeredCauldronBlock.LEVEL, 3));
            level.playSound(null, pos, SoundEvents.BUCKET_EMPTY, SoundSource.BLOCKS, 1.0F, 1.0F);
            level.gameEvent(player, GameEvent.FLUID_PLACE, pos);
        }
        return ItemInteractionResult.sidedSuccess(level.isClientSide);
    }
}

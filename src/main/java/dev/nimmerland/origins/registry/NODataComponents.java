package dev.nimmerland.origins.registry;

import com.mojang.serialization.Codec;
import dev.nimmerland.origins.NimmerlandOrigins;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class NODataComponents {
    public static final DeferredRegister.DataComponents REGISTER =
            DeferredRegister.createDataComponents(net.minecraft.core.registries.Registries.DATA_COMPONENT_TYPE, NimmerlandOrigins.MOD_ID);

    /** Seconds of filling/draining (helmets) or of rain soaked up (umbrella). */
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> PROGRESS =
            REGISTER.registerComponentType("progress", b -> b
                    .persistent(Codec.INT)
                    .networkSynchronized(ByteBufCodecs.VAR_INT));

    private NODataComponents() {}
}

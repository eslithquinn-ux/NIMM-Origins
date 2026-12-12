package dev.nimmerland.origins;

import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

@Mod(NimmerlandOrigins.MOD_ID)
public final class NimmerlandOrigins {
    public static final String MOD_ID = "nimmerland_origins";
    private static final Logger LOGGER = LogUtils.getLogger();

    public NimmerlandOrigins() {
        LOGGER.info("Nimmerland Origins foundation loaded; gameplay port not yet implemented.");
    }
}

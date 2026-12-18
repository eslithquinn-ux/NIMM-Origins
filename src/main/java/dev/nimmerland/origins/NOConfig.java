package dev.nimmerland.origins;

import net.neoforged.neoforge.common.ModConfigSpec;

/** Server config (world/serverconfig/nimmerland_origins-server.toml). Values ported from Origins: Accessibilities. */
public final class NOConfig {
    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.IntValue DIVING_TRANSFORM_SECONDS;
    public static final ModConfigSpec.IntValue LANDWALKING_TRANSFORM_SECONDS;
    public static final ModConfigSpec.DoubleValue RESPIRATION_MULTIPLIER;
    public static final ModConfigSpec.IntValue UMBRELLA_RAIN_SECONDS;
    public static final ModConfigSpec.DoubleValue UMBRELLA_ZOMBIE_CHANCE;

    static {
        ModConfigSpec.Builder b = new ModConfigSpec.Builder();
        b.push("helmets");
        DIVING_TRANSFORM_SECONDS = b
                .comment("Seconds underwater before a Diving Helmet fills up and becomes a Landwalking Helmet.")
                .defineInRange("divingTransformSeconds", 600, 1, Integer.MAX_VALUE);
        LANDWALKING_TRANSFORM_SECONDS = b
                .comment("Seconds out of water before a Landwalking Helmet runs dry and becomes a Diving Helmet.")
                .defineInRange("landwalkingTransformSeconds", 600, 1, Integer.MAX_VALUE);
        RESPIRATION_MULTIPLIER = b
                .comment("Each Respiration level adds this many times the base time to both helmets.")
                .defineInRange("respirationMultiplier", 1.0, 0.0, 100.0);
        b.pop();
        b.push("umbrella");
        UMBRELLA_RAIN_SECONDS = b
                .comment("Seconds an umbrella keeps out rain before it is soaked. A soaked umbrella dries back on its own.")
                .defineInRange("rainSeconds", 600, 1, Integer.MAX_VALUE);
        UMBRELLA_ZOMBIE_CHANCE = b
                .comment("Chance for a zombie to spawn holding a random-coloured umbrella on Hard difficulty.")
                .defineInRange("zombieSpawnChance", 0.05, 0.0, 1.0);
        b.pop();
        SPEC = b.build();
    }

    private NOConfig() {}
}

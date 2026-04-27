package icu.kudikan.mi_itemfluid_hatch;

import icu.kudikan.mi_itemfluid_hatch.util.ConfigBuilder;
import net.neoforged.neoforge.common.ModConfigSpec;


public final class ModConfig {
    public static final ModConfig INSTANCE;
    public static final ModConfigSpec SPEC;

    static {
        var builder = new ConfigBuilder();
        INSTANCE = new ModConfig(builder);
        SPEC = builder.build();
    }


    private ModConfig(ConfigBuilder builder) {
    }
}

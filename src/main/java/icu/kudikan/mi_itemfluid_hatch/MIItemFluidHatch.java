package icu.kudikan.mi_itemfluid_hatch;

import icu.kudikan.mi_itemfluid_hatch.datagen.MimsfDatagenServer;
import icu.kudikan.mi_itemfluid_hatch.machines.init.MultiblockBusHatches;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@Mod(MIItemFluidHatch.MODID)
public class MIItemFluidHatch {
    public static final String MODID = "mi_itemfluid_hatch";

    public MIItemFluidHatch(IEventBus modEventBus, ModContainer modContainer, Dist dist) {
        modContainer.registerConfig(net.neoforged.fml.config.ModConfig.Type.STARTUP, ModConfig.SPEC);
        MultiblockBusHatches.init();

        modEventBus.addListener(GatherDataEvent.class, event -> {
            MimsfDatagenServer.configure(
                    event.getGenerator(),
                    event.getExistingFileHelper(),
                    event.getLookupProvider(),
                    event.includeServer(),
                    false);
        });

//        modEventBus.addListener(AddPackFindersEvent.class, event -> {
//            if (dist == Dist.DEDICATED_SERVER && event.getPackType() == PackType.SERVER_DATA
//                    && MimsfConfig.INSTANCE.datagenOnStartup.getAsBoolean()) {
//                RuntimeDataGen.run(MimsfDatagenServer::configure);
//            }

//            if (MimsfConfig.INSTANCE.datagenOnStartup.getAsBoolean()) {
//                event.addRepositorySource(consumer -> {
//                    consumer.accept(new Pack(
//                            new PackLocationInfo(
//                                    "mimsf/generated",
//                                    Component.translatable("text.mimsf.GeneratedResources"),
//                                    PackSource.BUILT_IN,
//                                    Optional.empty()),
//                            BuiltInPackSource.fixedResources(new GeneratedPathPackResources(
//                                    FMLPaths.GAMEDIR.get().resolve("mimsf/generated_resources"),
//                                    event.getPackType())),
//                            new Pack.Metadata(
//                                    Component.translatable("text.mimsf.GeneratedResourcesDescription"),
//                                    PackCompatibility.COMPATIBLE,
//                                    FeatureFlagSet.of(),
//                                    List.of(),
//                                    false),
//                            new PackSelectionConfig(true, Pack.Position.TOP, false)));
//                });
//            }
//        });
    }
}

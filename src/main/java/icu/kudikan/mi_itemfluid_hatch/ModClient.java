package icu.kudikan.mi_itemfluid_hatch;


import icu.kudikan.mi_itemfluid_hatch.datagen.MimsfDatagenClient;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.Objects;

@Mod(value = MIItemFluidHatch.MODID, dist = Dist.CLIENT)
public class ModClient {
    public ModClient(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);

        var modBus = ModLoadingContext.get().getActiveContainer().getEventBus();
        Objects.requireNonNull(modBus);

        modBus.addListener(GatherDataEvent.class, event -> {
            MimsfDatagenClient.configure(
                    event.getGenerator(),
                    event.getExistingFileHelper(),
                    event.getLookupProvider(),
                    event.includeServer(),
                    false);
        });

//        if (MimsfConfig.INSTANCE.datagenOnStartup.getAsBoolean()) {
//            modBus.addListener(AddPackFindersEvent.class, event -> {
//                if (event.getPackType() == PackType.CLIENT_RESOURCES) {
//                    RuntimeDataGen.run(MimsfDatagenClient::configure, MimsfDatagenServer::configure);
//                }
//            });
//        }
    }
}
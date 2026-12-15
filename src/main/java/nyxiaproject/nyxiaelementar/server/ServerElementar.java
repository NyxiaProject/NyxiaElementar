package nyxiaproject.nyxiaelementar.server;

import net.minecraft.data.DataGenerator;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import nyxiaproject.nyxiaelementar.common.Global;
import nyxiaproject.nyxiaelementar.server.datagen.ElementalItemTagsProvider;

@Mod(value = Global.MOD_ID,dist = Dist.DEDICATED_SERVER)
public class ServerElementar {
    public ServerElementar(IEventBus eventBus, ModContainer modContainer){
        Global.info("server iniciado");
        eventBus.addListener(this::gatherServerData);
    }
    public void gatherServerData(GatherDataEvent.Server event){
        DataGenerator generator = event.getGenerator();
        event.getGenerator().addProvider(true,
                new ElementalItemTagsProvider(generator.getPackOutput(),event.getWorldLookupProvider(),Global.MOD_ID)
        );
    }
}

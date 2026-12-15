package nyxiaproject.nyxiaelementar.client;

import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import nyxiaproject.nyxiaelementar.client.datagen.ElementalLanguageProvider;
import nyxiaproject.nyxiaelementar.client.datagen.ElementalModelProvider;
import nyxiaproject.nyxiaelementar.common.Global;

@Mod(value = Global.MOD_ID,dist = Dist.CLIENT)
public class ClientElementar {
    public ClientElementar(IEventBus eventBus, ModContainer modContainer){
        Global.info("client iniciado");

        eventBus.addListener(this::gatherClientData);

    }
    public void gatherClientData(GatherDataEvent.Client event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();

        event.createProvider(ElementalModelProvider::new);
        generator.addProvider(true,
            new ElementalLanguageProvider(packOutput,Global.MOD_ID,"pt_br")
        );
        //generator.addProvider(true,new ManaLanguageProvider(packOutput,MOD_ID,"pt_br"));
    }
}

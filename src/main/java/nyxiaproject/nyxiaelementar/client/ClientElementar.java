package nyxiaproject.nyxiaelementar.client;

import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import nyxiaproject.nyxiaelementar.client.datagen.ElementalLanguageProvider;
import nyxiaproject.nyxiaelementar.client.datagen.ElementalModelProvider;
import nyxiaproject.nyxiaelementar.client.model.WingCurioRenderer;
import nyxiaproject.nyxiaelementar.common.Global;
import nyxiaproject.nyxiaelementar.common.ItemsRegistries;
import top.theillusivec4.curios.api.client.ICurioRenderer;

@Mod(value = Global.MOD_ID,dist = Dist.CLIENT)
public class ClientElementar {
    public static final ClientAbilities ABILITIES = new ClientAbilities();

    public ClientElementar(IEventBus eventBus, ModContainer modContainer){
        Global.info("client iniciado");
        KeyCategories.registers();

        eventBus.addListener(this::gatherClientData);
        eventBus.addListener(this::onAddLayers);
    }

    private void onAddLayers(EntityRenderersEvent.AddLayers event){
        ICurioRenderer.register(ItemsRegistries.ELEMENTAL_STONE.registry.get(), WingCurioRenderer::new);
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

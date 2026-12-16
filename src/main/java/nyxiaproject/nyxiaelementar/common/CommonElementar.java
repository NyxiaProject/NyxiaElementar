package nyxiaproject.nyxiaelementar.common;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import nyxiaproject.nyxiaelementar.common.items.ElementalAttributes;

import java.util.concurrent.CompletableFuture;

import static nyxiaproject.nyxiaelementar.common.Global.MOD_ID;

@Mod(MOD_ID)
public class CommonElementar {
    public CommonElementar(IEventBus eventBus, ModContainer modContainer){
        Global.info("common iniciado");
        //registro de data components
        //registro de items
        ItemsRegistries.register(eventBus);
        //registro de creative tabs
        CreativeInventoryTabs.register(eventBus);

        //?
        //registro de atributos
        ElementalAttributes.registers(eventBus);
        Global.commonDatagen(eventBus);
    }

}

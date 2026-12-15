package nyxiaproject.nyxiaelementar.common;

import com.mojang.logging.LogUtils;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import nyxiaproject.nyxiaelementar.common.items.ElementalAttributes;
import nyxiaproject.nyxiaelementar.common.datagen.CuriosDatagenProvider;
import org.slf4j.Logger;

import java.util.concurrent.CompletableFuture;

public class Global {
    public static final String MOD_ID = "nyxia_elementar";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static void info(String message){
        LOGGER.info(message);
    }
    public static void debug(String message){
        LOGGER.debug(message);
    }
    public static void error(String message){
        LOGGER.error(message);
    }
    public static void registers(IEventBus eventBus){
        //registro de data components
        //registro de items
        ItemsRegistries.register(eventBus);
        //registro de creative tabs
        //?
        //registro de atributos
        ElementalAttributes.registers(eventBus);
    }
    private static void gatherData(final GatherDataEvent.Server event) {
        DataGenerator generator = event.getGenerator();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getWorldLookupProvider();
        PackOutput output = generator.getPackOutput();
        generator.addProvider(
                true,new CuriosDatagenProvider(
                        Global.MOD_ID,output,
                        lookupProvider
                )
        );
    }
    public static void commonDatagen(IEventBus eventBus){
        eventBus.addListener(Global::gatherData);
    }
}

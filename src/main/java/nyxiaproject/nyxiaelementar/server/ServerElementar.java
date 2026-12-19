package nyxiaproject.nyxiaelementar.server;

import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.world.item.Item;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import nyxiaproject.nyxiaelementar.common.ElementalSlots;
import nyxiaproject.nyxiaelementar.common.Global;
import nyxiaproject.nyxiaelementar.common.ItemsRegistries;
import nyxiaproject.nyxiaelementar.server.datagen.ElementalItemTagsProvider;
import nyxiaproject.nyxiaelementar.server.datagen.ElementalStoneRecipeProvider;
import nyxiaproject.nyxiaelementar.server.tags.TagBuilder;

import java.util.ArrayList;
import java.util.List;

@Mod(value = Global.MOD_ID,dist = Dist.DEDICATED_SERVER)
public class ServerElementar {
    public static final ServerAbilities ABILITIES = new ServerAbilities();
    public static final ParticleEffects PARTICLES = new ParticleEffects();

    private static final List<TagBuilder<Item>> listTagBuilders = new ArrayList<>();

    public ServerElementar(IEventBus eventBus, ModContainer modContainer){
        Global.info("server iniciado");
        ServerElementar.ABILITIES.handlersRegister();
        //criaçao das tags

        TagBuilder<Item> tagSlotCuriosElemental = new TagBuilder<>(Registries.ITEM,"curios", ElementalSlots.ELEMENTAL.ID);
        tagSlotCuriosElemental.addItem(ItemsRegistries.ELEMENTAL_STONE);

        listTagBuilders.add(tagSlotCuriosElemental);

        eventBus.addListener(this::gatherServerData);
    }
    public void gatherServerData(GatherDataEvent.Server event){
        DataGenerator generator = event.getGenerator();
        event.getGenerator().addProvider(true,
                new ElementalItemTagsProvider(generator.getPackOutput(),event.getWorldLookupProvider(),Global.MOD_ID)
        );
    }
    public static List<TagBuilder<Item>> tagBuilders(){
        return listTagBuilders;
    }
}

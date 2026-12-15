package nyxiaproject.nyxiaelementar.client;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import nyxiaproject.nyxiaelementar.common.Global;

@Mod(value = Global.MOD_ID,dist = Dist.CLIENT)
public class ClientElementar {
    public ClientElementar(IEventBus eventBus, ModContainer modContainer){
        Global.info("client iniciado");
    }
}

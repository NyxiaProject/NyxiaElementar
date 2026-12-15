package nyxiaproject.nyxiaelementar.server;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import nyxiaproject.nyxiaelementar.common.Global;

@Mod(value = Global.MOD_ID,dist = Dist.DEDICATED_SERVER)
public class ServerElementar {
    public ServerElementar(IEventBus eventBus, ModContainer modContainer){
        Global.info("server iniciado");
    }
}

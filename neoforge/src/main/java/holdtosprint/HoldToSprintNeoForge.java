package holdtosprint;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.common.NeoForge;

@Mod(HoldToSprintNeoForge.MOD_ID)
public final class HoldToSprintNeoForge {
    public static final String MOD_ID = "holdtosprint";

    public HoldToSprintNeoForge(IEventBus modEventBus) {
        if (FMLEnvironment.dist == Dist.CLIENT) {
            Config.load();
            modEventBus.addListener(HoldToSprintClient::registerKeyMappings);
            NeoForge.EVENT_BUS.addListener(HoldToSprintClient::onClientTick);
        }
    }
}

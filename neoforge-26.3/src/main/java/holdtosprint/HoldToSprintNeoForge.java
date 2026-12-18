package holdtosprint;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;

@Mod(value = HoldToSprintNeoForge.MOD_ID, dist = Dist.CLIENT)
public final class HoldToSprintNeoForge {
    public static final String MOD_ID = "holdtosprint";

    public HoldToSprintNeoForge(IEventBus modEventBus) {
        Config.load();
        modEventBus.addListener(HoldToSprintClient::registerKeyMappings);
        NeoForge.EVENT_BUS.addListener(HoldToSprintClient::onClientTick);
    }
}

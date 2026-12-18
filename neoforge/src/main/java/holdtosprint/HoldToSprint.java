package holdtosprint;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;

/**
 * NeoForge 26.4 client entry point. The Fabric implementation remains separate and unchanged.
 */
@Mod(value = HoldToSprint.MOD_ID, dist = net.neoforged.api.distmarker.Dist.CLIENT)
public final class HoldToSprint {
    public static final String MOD_ID = "holdtosprint";

    public HoldToSprint(IEventBus modEventBus) {
        Config.load();
        modEventBus.addListener(ClientHooks::registerKeyMappings);
        NeoForge.EVENT_BUS.addListener(ClientHooks::onClientTick);
    }
}

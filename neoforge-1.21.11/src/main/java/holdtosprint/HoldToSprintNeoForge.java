package holdtosprint;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;

@Mod(value = "holdtosprint", dist = Dist.CLIENT)
public final class HoldToSprintNeoForge {
    public HoldToSprintNeoForge(IEventBus bus) {
        Config.load();
        bus.addListener(NeoForgeHooks::keys);
        NeoForge.EVENT_BUS.addListener(NeoForgeHooks::tick);
    }
}

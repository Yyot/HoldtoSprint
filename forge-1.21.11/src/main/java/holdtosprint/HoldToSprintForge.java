package holdtosprint;

import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.fml.common.Mod;

@Mod("holdtosprint")
public final class HoldToSprintForge {
    public HoldToSprintForge() {
        Config.load();
        RegisterKeyMappingsEvent.BUS.addListener(ForgeHooks::keys);
        TickEvent.ClientTickEvent.Post.BUS.addListener(ForgeHooks::tick);
    }
}

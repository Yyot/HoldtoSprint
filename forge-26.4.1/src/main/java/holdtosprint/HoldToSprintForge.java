package holdtosprint;

import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.fml.common.Mod;

@Mod(HoldToSprintForge.MOD_ID)
public final class HoldToSprintForge {
    public static final String MOD_ID = "holdtosprint";

    public HoldToSprintForge() {
        Config.load();
        RegisterKeyMappingsEvent.BUS.addListener(HoldToSprintClient::registerKeyMappings);
        TickEvent.ClientTickEvent.Post.BUS.addListener(HoldToSprintClient::onClientTick);
    }
}

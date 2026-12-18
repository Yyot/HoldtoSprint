package holdtosprint;

import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.event.TickEvent;

final class ForgeClientInit {
    private ForgeClientInit() {
    }

    static void init() {
        RegisterKeyMappingsEvent.BUS.addListener(HoldToSprintClient::registerKeyMappings);
        TickEvent.ClientTickEvent.Post.BUS.addListener(HoldToSprintClient::onClientTick);
    }
}

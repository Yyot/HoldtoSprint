package holdtosprint;

import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.event.TickEvent;

final class ForgeClientInit {
    private ForgeClientInit() {
    }

    static void init() {
        RegisterKeyMappingsEvent.BUS.addListener(ForgeHooks::keys);
        TickEvent.ClientTickEvent.Post.BUS.addListener(ForgeHooks::tick);
    }
}

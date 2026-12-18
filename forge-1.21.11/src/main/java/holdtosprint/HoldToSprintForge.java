package holdtosprint;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLEnvironment;

@Mod("holdtosprint")
public final class HoldToSprintForge {
    public HoldToSprintForge() {
        Config.load();
        if (FMLEnvironment.dist == Dist.CLIENT) {
            ForgeClientInit.init();
        }
    }
}

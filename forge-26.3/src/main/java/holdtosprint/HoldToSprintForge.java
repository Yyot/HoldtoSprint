package holdtosprint;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLEnvironment;

@Mod(HoldToSprintForge.MOD_ID)
public final class HoldToSprintForge {
    public static final String MOD_ID = "holdtosprint";

    public HoldToSprintForge() {
        Config.load();
        if (FMLEnvironment.dist == Dist.CLIENT) {
            ForgeClientInit.init();
        }
    }
}

package li.cil.oc;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(OpenComputers.MODID)
public class OpenComputers {
    public static final String MODID = "opencomputers";
    public static final Logger LOGGER = LogManager.getLogger(MODID);

    public OpenComputers(IEventBus modEventBus) {
        LOGGER.info("Initializing OpenComputers Reimagined for Minecraft 1.21.11 / NeoForge / Java 21");
        li.cil.oc.common.OCBlocks.register(modEventBus);
        li.cil.oc.common.OCItems.register(modEventBus);
    }
}

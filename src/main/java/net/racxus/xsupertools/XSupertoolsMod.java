package net.racxus.xsupertools;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

@Mod(XSupertoolsMod.MODID)
public class XSupertoolsMod {

    public static final String MODID = "x_supertools";
    public static final Logger LOGGER = LogUtils.getLogger();

    public XSupertoolsMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        XSupertoolsModItems.ITEMS.register(modEventBus);
        XSupertoolsModTabs.CREATIVE_MODE_TABS.register(modEventBus);

        modEventBus.addListener(this::commonSetup);
        MinecraftForge.EVENT_BUS.register(this);
    }

    private void commonSetup(net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent event) {
        LOGGER.info("x_supertools (Forge port) loaded - super tools work directly, no enchant needed.");
    }
}

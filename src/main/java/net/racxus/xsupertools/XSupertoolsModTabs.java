package net.racxus.xsupertools;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class XSupertoolsModTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(ForgeRegistries.CREATIVE_MODE_TABS, XSupertoolsMod.MODID);

    public static final RegistryObject<CreativeModeTab> SUPER_TOOLS_TAB = CREATIVE_MODE_TABS.register("x_supertools_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.x_supertools"))
                    .icon(() -> new ItemStack(XSupertoolsModItems.SUPER_TOOLS_PICKAXE.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(XSupertoolsModItems.SUPER_TOOLS_PICKAXE.get());
                        output.accept(XSupertoolsModItems.SUPER_TOOLS_AXE.get());
                        output.accept(XSupertoolsModItems.SUPER_TOOLS_SHOVEL.get());
                        output.accept(XSupertoolsModItems.SUPER_TOOLS_HOE.get());
                        output.accept(XSupertoolsModItems.SUPER_TOOLS_SWORD.get());
                    })
                    .build());
}

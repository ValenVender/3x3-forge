package net.racxus.xsupertools;

import net.minecraft.world.item.*;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class XSupertoolsModItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, XSupertoolsMod.MODID);

    // Semua tool memakai SuperToolsTier: cepat, damage besar, durability tinggi,
    // dan langsung aktif tanpa perlu di-enchant.

    public static final RegistryObject<Item> SUPER_TOOLS_PICKAXE = ITEMS.register("super_tools_pickaxe",
            () -> new PickaxeItem(SuperToolsTier.SUPER_TOOLS,
                    new Item.Properties().attributes(
                            PickaxeItem.createAttributes(SuperToolsTier.SUPER_TOOLS, 1.0F, -2.8F))));

    public static final RegistryObject<Item> SUPER_TOOLS_AXE = ITEMS.register("super_tools_axe",
            () -> new AxeItem(SuperToolsTier.SUPER_TOOLS,
                    new Item.Properties().attributes(
                            AxeItem.createAttributes(SuperToolsTier.SUPER_TOOLS, 6.0F, -3.0F))));

    public static final RegistryObject<Item> SUPER_TOOLS_SHOVEL = ITEMS.register("super_tools_shovel",
            () -> new ShovelItem(SuperToolsTier.SUPER_TOOLS,
                    new Item.Properties().attributes(
                            ShovelItem.createAttributes(SuperToolsTier.SUPER_TOOLS, 1.5F, -3.0F))));

    public static final RegistryObject<Item> SUPER_TOOLS_HOE = ITEMS.register("super_tools_hoe",
            () -> new HoeItem(SuperToolsTier.SUPER_TOOLS,
                    new Item.Properties().attributes(
                            HoeItem.createAttributes(SuperToolsTier.SUPER_TOOLS, -1.0F, 0.0F))));

    public static final RegistryObject<Item> SUPER_TOOLS_SWORD = ITEMS.register("super_tools_sword",
            () -> new SwordItem(SuperToolsTier.SUPER_TOOLS,
                    new Item.Properties().attributes(
                            SwordItem.createAttributes(SuperToolsTier.SUPER_TOOLS, 9.0F, -2.2F))));
}

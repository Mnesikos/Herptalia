package com.github.mnesikos.herptalia.item;

import com.github.mnesikos.herptalia.Herptalia;
import com.github.mnesikos.herptalia.entity.HerpEntities;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.zawamod.zawa.world.item.ZawaEggItem;

public class HerpItems {
    public static final DeferredRegister<Item> ITEMS_REGISTRAR = DeferredRegister.create(ForgeRegistries.ITEMS, Herptalia.MOD_ID);
    public static final DeferredRegister<Item> DECORATIONS_REGISTRAR = DeferredRegister.create(ForgeRegistries.ITEMS, Herptalia.MOD_ID);

    public static final RegistryObject<Item> AMERICAN_ALLIGATOR_EGG = ITEMS_REGISTRAR.register("american_alligator_egg", () -> new ZawaEggItem(HerpEntities.AMERICAN_ALLIGATOR, new Item.Properties().stacksTo(16)));
}

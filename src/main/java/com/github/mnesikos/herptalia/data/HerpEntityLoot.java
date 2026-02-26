package com.github.mnesikos.herptalia.data;

import com.github.mnesikos.herptalia.Herptalia;
import com.github.mnesikos.herptalia.entity.HerpEntities;
import net.minecraft.data.loot.packs.VanillaEntityLoot;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.functions.LootingEnchantFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.registries.ForgeRegistries;
import org.zawamod.zawa.data.ZawaLoot;
import org.zawamod.zawa.world.item.ZawaItems;

import java.util.Map;
import java.util.stream.Stream;

public class HerpEntityLoot extends VanillaEntityLoot {
    @Override
    public void generate() {
        add(HerpEntities.AMERICAN_ALLIGATOR.get(), ZawaLoot.createCookedItemTable(ZawaItems.LARGE_MEAT.get(), 2)
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F)).add(addItemWithLooting(Items.LEATHER, 6))));
    }

    private LootPoolEntryContainer.Builder<?> addItemWithLooting(ItemLike item, int maxCount) {
        return LootItem.lootTableItem(item)
                .apply(SetItemCountFunction.setCount(UniformGenerator.between(0.0F, maxCount)))
                .apply(LootingEnchantFunction.lootingMultiplier(UniformGenerator.between(0.0F, 1.0F)));
    }

    @Override
    protected Stream<EntityType<?>> getKnownEntityTypes() {
        return ForgeRegistries.ENTITY_TYPES.getEntries().stream()
                .filter(e -> e.getKey().location().getNamespace().equals(Herptalia.MOD_ID))
                .map(Map.Entry::getValue);
    }
}

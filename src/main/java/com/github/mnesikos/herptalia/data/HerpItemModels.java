package com.github.mnesikos.herptalia.data;

import com.github.mnesikos.herptalia.Herptalia;
import com.github.mnesikos.herptalia.item.HerpItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;

public class HerpItemModels extends ItemModelProvider {
    public HerpItemModels(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Herptalia.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        for (ResourceLocation entityLoc : ForgeRegistries.ENTITY_TYPES.getKeys().stream().filter(key -> key.getNamespace().equals(Herptalia.MOD_ID)).toList()) {
            basicItem(entityLoc.withSuffix("_spawn_egg"));
        }
        basicItem(HerpItems.AMERICAN_ALLIGATOR_EGG.get());
    }
}

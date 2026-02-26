package com.github.mnesikos.herptalia.data;

import com.github.mnesikos.herptalia.Herptalia;
import com.github.mnesikos.herptalia.entity.HerpEntities;
import net.minecraft.data.PackOutput;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraftforge.common.data.LanguageProvider;
import net.minecraftforge.registries.RegistryObject;

public class HerpLang extends LanguageProvider {
    public HerpLang(PackOutput output) {
        super(output, Herptalia.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        addEntityTranslationsWithEggItem(HerpEntities.AMERICAN_ALLIGATOR, "American Alligator");
        addDataBookEntries(HerpEntities.AMERICAN_ALLIGATOR, 3, new String[]{"Mississippi", "Florida", "Everglade"}, "Alligator mississippiensis",
                "Reptile", "Americas", "Least Concern",
                "pretend I wrote out a long informational blurb here");
    }

    private <T extends Mob> void addEntityTranslationsWithEggItem(RegistryObject<EntityType<T>> entity, String name) {
        addEntityTranslations(entity, name);
        add("item." + Herptalia.MOD_ID + "." + entity.getKey().location().getPath() + "_egg", name + " Egg");
    }

    private <T extends Mob> void addEntityTranslations(RegistryObject<EntityType<T>> entity, String name) {
        add(entity.get(), name);
        add("item." + Herptalia.MOD_ID + "." + entity.getKey().location().getPath() + "_spawn_egg", name + " Spawn Egg");
    }

    private <T extends Mob> void addDataBookEntries(RegistryObject<EntityType<T>> entity, int variants, String[] variantNames,
                                                    String scientificName,
                                                    String range,
                                                    String conservationStatus,
                                                    String taxonomicClass,
                                                    String blurb) {
        String entityPath = entity.getKey().location().getPath();
        for (int i = 0; i < variants; i++)
            add("variant." + Herptalia.MOD_ID + "." + entityPath + "_" + i, variantNames[i]);
        add("scientific." + Herptalia.MOD_ID + "." + entityPath, scientificName);
        add("range." + Herptalia.MOD_ID + "." + entityPath, range);
        add("conservation_status." + Herptalia.MOD_ID + "." + entityPath, conservationStatus);
        add("taxonomic_class." + Herptalia.MOD_ID + "." + entityPath, taxonomicClass);
        add("informational_blurb." + Herptalia.MOD_ID + "." + entityPath, blurb);
    }

    private <T extends Mob> void addDataBookEntries(RegistryObject<EntityType<T>> entity, int variants, String[] variantNames,
                                                    String overallSpeciesRange,
                                                    String taxonomicClass,
                                                    String overallSpeciesBlurb,
                                                    String[] scientificNames,
                                                    String[] ranges,
                                                    String[] conservationStatuses,
                                                    String[] variantBlurbs) {
        String entityPath = entity.getKey().location().getPath();
        for (int i = 0; i < variants; i++) {
            add("variant." + Herptalia.MOD_ID + "." + entityPath + "_" + i, variantNames[i]);
            add("scientific." + Herptalia.MOD_ID + "." + entityPath + "_" + i, scientificNames[i]);
            add("range." + Herptalia.MOD_ID + "." + entityPath + "_" + i, ranges[i]);
            add("conservation_status." + Herptalia.MOD_ID + "." + entityPath + "_" + i, conservationStatuses[i]);
            add("informational_blurb." + Herptalia.MOD_ID + "." + entityPath + "_" + i, variantBlurbs[i]);
        }
        add("range." + Herptalia.MOD_ID + "." + entityPath, overallSpeciesRange);
        add("taxonomic_class." + Herptalia.MOD_ID + "." + entityPath, taxonomicClass);
        add("informational_blurb." + Herptalia.MOD_ID + "." + entityPath, overallSpeciesBlurb);
    }
}

package com.github.mnesikos.herptalia.data;

import com.github.mnesikos.herptalia.Herptalia;
import com.github.mnesikos.herptalia.entity.HerpEntities;
import com.github.mnesikos.herptalia.item.HerpItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;
import org.zawamod.zawa.tags.ZawaEntityTypeTags;

import java.util.concurrent.CompletableFuture;

public class HerpTagsProviders {
    public static class HerpEntityTypeTagsProvider extends EntityTypeTagsProvider {
        public HerpEntityTypeTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
            super(output, lookupProvider, Herptalia.MOD_ID, existingFileHelper);
        }

        @Override
        protected void addTags(HolderLookup.Provider provider) {
            tag(ZawaEntityTypeTags.ZOO_ANIMALS).add(
                    HerpEntities.AMERICAN_ALLIGATOR.get()
            );
        }
    }

    public static class HerpBlockTagsProvider extends BlockTagsProvider {
        public HerpBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
            super(output, lookupProvider, Herptalia.MOD_ID, existingFileHelper);
        }

        @Override
        protected void addTags(HolderLookup.Provider provider) {

        }
    }

    public static class HerpItemTagsProvider extends ItemTagsProvider {
        public HerpItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, BlockTagsProvider tagsProvider, @Nullable ExistingFileHelper existingFileHelper) {
            super(output, lookupProvider, tagsProvider.contentsGetter(), Herptalia.MOD_ID, existingFileHelper);
        }

        @Override
        protected void addTags(HolderLookup.Provider provider) {
            tag(Tags.Items.EGGS).add(
                    HerpItems.AMERICAN_ALLIGATOR_EGG.get()
            );
        }
    }
}

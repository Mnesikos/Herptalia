package com.github.mnesikos.herptalia;

import com.github.mnesikos.herptalia.block.HerpBlocks;
import com.github.mnesikos.herptalia.client.model.HerpModelLayers;
import com.github.mnesikos.herptalia.data.HerpEntityLoot;
import com.github.mnesikos.herptalia.data.HerpItemModels;
import com.github.mnesikos.herptalia.data.HerpLang;
import com.github.mnesikos.herptalia.data.HerpTagsProviders;
import com.github.mnesikos.herptalia.entity.HerpEntities;
import com.github.mnesikos.herptalia.item.HerpItems;
import com.github.mnesikos.herptalia.sounds.HerpSounds;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.util.Tuple;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.zawamod.zawa.Zawa;

import java.util.Collections;
import java.util.List;
import java.util.function.Supplier;

@Mod(Herptalia.MOD_ID)
public class Herptalia {
    public static final String MOD_ID = "herptalia";

    public Herptalia() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();

        HerpEntities.REGISTRY.initialize();
        HerpItems.ITEMS_REGISTRAR.register(bus);
        HerpItems.DECORATIONS_REGISTRAR.register(bus);
        HerpBlocks.REGISTRAR.register(bus);
        HerpSounds.REGISTRAR.register(bus);

        bus.addListener(this::addCreativeTabs);
        bus.addListener(this::setup);
        bus.addListener(this::gatherData);
        bus.addListener(this::registerLayerDefinitions);
        bus.addListener(this::setupClient);
    }

    private void addCreativeTabs(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == Zawa.ITEMS_GROUP.getKey()) {
            HerpItems.ITEMS_REGISTRAR.getEntries().forEach(item -> event.accept(item.get()));
        }
        if (event.getTabKey() == Zawa.DECORATIONS_GROUP.getKey()) {
            HerpItems.DECORATIONS_REGISTRAR.getEntries().forEach(item -> event.accept(item.get()));
        }
        if (event.getTabKey() == Zawa.ENTITIES_GROUP.getKey()) {
            HerpEntities.REGISTRY.itemRegistrar.getEntries().forEach(item -> event.accept(item.get()));
        }
    }

    private void setup(final FMLCommonSetupEvent event) {
        HerpEntities.registerSpawnPlacements();
    }

    private void gatherData(final GatherDataEvent event) {
        DataGenerator dataGenerator = event.getGenerator();
        PackOutput packOutput = dataGenerator.getPackOutput();
//        dataGenerator.addProvider(event.includeClient(), new HerpBlockModels(packOutput, event.getExistingFileHelper()));
//        dataGenerator.addProvider(event.includeClient(), new HerpBlockStates(packOutput, event.getExistingFileHelper()));
        dataGenerator.addProvider(event.includeClient(), new HerpItemModels(packOutput, event.getExistingFileHelper()));
        dataGenerator.addProvider(event.includeClient(), new HerpLang(packOutput));

        HerpTagsProviders.HerpBlockTagsProvider blockTagsProvider = new HerpTagsProviders.HerpBlockTagsProvider(packOutput, event.getLookupProvider(), event.getExistingFileHelper());
        dataGenerator.addProvider(event.includeServer(), blockTagsProvider);
        dataGenerator.addProvider(event.includeServer(), new HerpTagsProviders.HerpItemTagsProvider(packOutput, event.getLookupProvider(), blockTagsProvider, event.getExistingFileHelper()));
        dataGenerator.addProvider(event.includeServer(), new HerpTagsProviders.HerpEntityTypeTagsProvider(packOutput, event.getLookupProvider(), event.getExistingFileHelper()));
        dataGenerator.addProvider(event.includeServer(), new LootTableProvider(packOutput, Collections.emptySet(), List.of(
//                new LootTableProvider.SubProviderEntry(HerpBlockLoot::new, LootContextParamSets.BLOCK),
                new LootTableProvider.SubProviderEntry(HerpEntityLoot::new, LootContextParamSets.ENTITY))));
//        dataGenerator.addProvider(event.includeServer(), new HerpRecipeProvider(packOutput));
    }

    private void setupClient(final FMLClientSetupEvent event) {
        HerpEntities.registerRenderers();
        HerpBlocks.setRenderLayers();
    }

    public void registerLayerDefinitions(final EntityRenderersEvent.RegisterLayerDefinitions event) {
        for (Tuple<ModelLayerLocation, Supplier<LayerDefinition>> layer : HerpModelLayers.MODEL_LAYERS_LIST) {
            event.registerLayerDefinition(layer.getA(), layer.getB());
        }
    }
}

package com.github.mnesikos.herptalia.entity;

import com.github.mnesikos.herptalia.Herptalia;
import com.github.mnesikos.herptalia.client.render.entity.AmericanAlligatorRenderer;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.registries.RegistryObject;
import org.zawamod.zawa.world.entity.ZawaEntityRegistry;
import org.zawamod.zawa.world.entity.animal.ZawaBaseEntity;

public class HerpEntities {
    public static final ZawaEntityRegistry REGISTRY = new ZawaEntityRegistry(Herptalia.MOD_ID);

    public static final RegistryObject<EntityType<AmericanAlligatorEntity>> AMERICAN_ALLIGATOR = REGISTRY.builder(AmericanAlligatorEntity::new, MobCategory.CREATURE)
            .attributes(AmericanAlligatorEntity::registerAmericanAlligatorAttributes)
            .data(mobBuilder -> mobBuilder.sized(1.0F, 1.0F).clientTrackingRange(10))
            .build("american_alligator");

    public static void registerSpawnPlacements() {
        SpawnPlacements.register(AMERICAN_ALLIGATOR.get(), SpawnPlacements.Type.NO_RESTRICTIONS, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, ZawaBaseEntity::checkSemiAquaticSpawnRules);
    }

    public static void registerRenderers() {
        EntityRenderers.register(AMERICAN_ALLIGATOR.get(), AmericanAlligatorRenderer::new);
    }
}

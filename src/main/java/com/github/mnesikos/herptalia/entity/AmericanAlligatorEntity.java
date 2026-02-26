package com.github.mnesikos.herptalia.entity;

import com.github.mnesikos.herptalia.item.HerpItems;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import org.zawamod.zawa.world.entity.OviparousEntity;
import org.zawamod.zawa.world.entity.ai.goal.ZawaMeleeAttackGoal;
import org.zawamod.zawa.world.entity.animal.ZawaSemiAquaticEntity;

public class AmericanAlligatorEntity extends ZawaSemiAquaticEntity implements OviparousEntity {
    public AmericanAlligatorEntity(EntityType<? extends ZawaSemiAquaticEntity> type, Level world) {
        super(type, world);
    }

    public static AttributeSupplier.Builder registerAmericanAlligatorAttributes() {
        return createMobAttributes().add(Attributes.MOVEMENT_SPEED, 0.225F).add(Attributes.MAX_HEALTH, 24.0F).add(Attributes.ATTACK_DAMAGE, 6.0F);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(5, new ZawaMeleeAttackGoal(this, 2.0D, 1.33D, true));
        this.targetSelector.addGoal(3, new HurtByTargetGoal(this));
    }

    @Override
    public float swimSpeedMultiplier() {
        return 1.0F;
    }

    @Override
    public boolean canBabySwim() {
        return true;
    }

    @Override
    protected float getStandingEyeHeight(Pose pose, EntityDimensions size) {
        return super.getStandingEyeHeight(pose, size); //todo
    }

    @Override
    public float getScale() {
        return super.getScale(); // todo
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel world, AgeableMob entity) {
        return HerpEntities.AMERICAN_ALLIGATOR.get().create(world);
    }

    @Override
    public ItemStack getBreedEggItem() {
        return HerpItems.AMERICAN_ALLIGATOR_EGG.get().getDefaultInstance();
    }

    @Override
    public boolean doHurtTarget(Entity entity) {
        boolean hurtTarget = super.doHurtTarget(entity);
//        if (hurtTarget) playSound(HerpSounds.AMERICAN_ALLIGATOR_ATTACKING.get(), 1.0F, 1.0F); //todo
        return hurtTarget;
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound() {
        return super.getAmbientSound();
//        return HerpSounds.AMERICAN_ALLIGATOR_AMBIENT.get(); //todo
    }

    @Override
    protected @Nullable SoundEvent getHurtSound(DamageSource source) {
        return super.getHurtSound(source);
//        return HerpSounds.AMERICAN_ALLIGATOR_HURT.get(); //todo
    }

    @Override
    protected void playStepSound(BlockPos p_20135_, BlockState p_20136_) {
        SoundEvent shamble = isBaby() ? SoundEvents.TURTLE_SHAMBLE_BABY : SoundEvents.TURTLE_SHAMBLE;
        this.playSound(shamble, 0.15F, 1.0F);
    }
}

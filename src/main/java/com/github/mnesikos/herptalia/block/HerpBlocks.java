package com.github.mnesikos.herptalia.block;

import com.github.mnesikos.herptalia.Herptalia;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class HerpBlocks {
    public static final DeferredRegister<Block> REGISTRAR = DeferredRegister.create(ForgeRegistries.BLOCKS, Herptalia.MOD_ID);

    @OnlyIn(Dist.CLIENT)
    public static void setRenderLayers() {}
}

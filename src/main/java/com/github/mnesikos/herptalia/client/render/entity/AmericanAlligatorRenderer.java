package com.github.mnesikos.herptalia.client.render.entity;

import com.github.mnesikos.herptalia.client.model.AmericanAlligatorModel;
import com.github.mnesikos.herptalia.client.model.HerpModelLayers;
import com.github.mnesikos.herptalia.entity.AmericanAlligatorEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import org.zawamod.zawa.client.renderer.entity.ZawaMobRenderer;

public class AmericanAlligatorRenderer extends ZawaMobRenderer<AmericanAlligatorEntity, AmericanAlligatorModel> {
    public AmericanAlligatorRenderer(EntityRendererProvider.Context context) {
        super(context, new AmericanAlligatorModel.Adult(context.bakeLayer(HerpModelLayers.AMERICAN_ALLIGATOR_ADULT)), new AmericanAlligatorModel.Child(context.bakeLayer(HerpModelLayers.AMERICAN_ALLIGATOR_CHILD)), 0.7F);
    }

    @Override
    protected void scale(AmericanAlligatorEntity entity, PoseStack matrixStack, float partialTickTime) {
        super.scale(entity, matrixStack, partialTickTime); // todo
    }

    @Override
    protected boolean isSexuallyDimorphic() {
        return super.isSexuallyDimorphic(); //todo
    }
}

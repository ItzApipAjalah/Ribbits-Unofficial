package com.yungnickyoung.minecraft.ribbits.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.yungnickyoung.minecraft.ribbits.client.model.RibbitModel;
import com.yungnickyoung.minecraft.ribbits.data.RibbitData;
import com.yungnickyoung.minecraft.ribbits.entity.RibbitEntity;
import com.yungnickyoung.minecraft.ribbits.module.DataTicketModule;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.resources.Identifier;
import software.bernie.geckolib.cache.model.GeoBone;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.renderer.base.GeoRenderState;

public class RibbitRenderer<R extends LivingEntityRenderState & GeoRenderState> extends GeoEntityRenderer<RibbitEntity, R> {

    public RibbitRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new RibbitModel());
    }

    @Override
    public net.minecraft.client.renderer.rendertype.RenderType getRenderType(R renderState, Identifier texture) {
        return RenderTypes.entityCutoutNoCull(texture);
    }

    @Override
    public Identifier getTextureLocation(R renderState) {
        return super.getTextureLocation(renderState);
    }

    @Override
    public float getMotionAnimThreshold(RibbitEntity animatable) {
        return 0.0005f;
    }

    @Override
    public void adjustModelBonesForRender(software.bernie.geckolib.renderer.base.RenderPassInfo<R> info, software.bernie.geckolib.renderer.base.BoneSnapshots snapshots) {
        super.adjustModelBonesForRender(info, snapshots);

        java.util.Set<String> visibleBones = info.renderState().getGeckolibData(DataTicketModule.DT_VISIBLE_BONES);
        if (visibleBones != null) {
            for (String boneName : RibbitModel.ALL_DYNAMIC_BONES) {
                snapshots.get(boneName).ifPresent(snapshot -> {
                    snapshot.skipRender(!visibleBones.contains(boneName));
                });
            }
        }
    }
}

/*
 * Copyright (c) 2026 Nyxia SMP / Gabriel Synapse
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * É PROIBIDA a remoção ou alteração deste aviso de direitos autorais e dos créditos do autor original em qualquer cópia, modificação ou redistribuição deste código-fonte.
 *
 * Licenciado sob a Licença MIT.
 */

package nyxiaproject.nyxiaelementar.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import nyxiaproject.nyxiaelementar.client.ClientElementar;
import nyxiaproject.nyxiaelementar.client.WingDataTickets;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.client.ICurioRenderer;

public class WingCurioRenderer implements ICurioRenderer {
    private final WingGeoRenderer geoRenderer = new WingGeoRenderer();
    private final WingGeoAnimatable geoAnimatable = new WingGeoAnimatable();

    @Override
    public <S extends LivingEntityRenderState, M extends EntityModel<? super S>> void render(
            ItemStack stack,
            SlotContext slotContext,
            PoseStack poseStack,
            SubmitNodeCollector submitNodeCollector,
            int packedLight,
            S renderState,
            RenderLayerParent<S, M> renderLayerParent,
            EntityRendererProvider.Context context,
            float yRotation,
            float xRotation) {
        if (stack.isEmpty() || renderState == null) {
            return;
        }

        LivingEntity entity = slotContext.entity();
        Player player = (Player) entity;
        boolean is_moving = entity.getSpeed() > 0.1F;
        boolean is_fly    = ClientElementar.ABILITIES.isFly(player);
        boolean is_idle   = !(is_moving && is_fly);
        geoRenderer.setCacheState(WingDataTickets.IS_MOVING,is_moving);
        geoRenderer.setCacheState(WingDataTickets.IS_FLY,is_fly);
        geoRenderer.setCacheState(WingDataTickets.IS_IDLE,is_idle);

        poseStack.pushPose();

        if (renderLayerParent != null && renderLayerParent.getModel() instanceof HumanoidModel<?> humanoidModel) {
            humanoidModel.body.translateAndRotate(poseStack);

        }
        poseStack.rotateDegrees(Axis.ZP,180F);
        poseStack.translate(0.0D, -1.5D, 0.0D);

        float partialTick = renderState.partialTick;
        CameraRenderState cameraRenderState = buildCameraRenderState(partialTick);

        geoRenderer.performRenderPass(
                geoAnimatable,
                stack,
                poseStack,
                submitNodeCollector,
                cameraRenderState,
                packedLight,
                partialTick
        );

        poseStack.popPose();
    }

    private CameraRenderState buildCameraRenderState(float partialTick) {
        CameraRenderState cameraRenderState = new CameraRenderState();
        Camera camera = Minecraft.getInstance().gameRenderer.mainCamera();
        cameraRenderState.pos = camera.position();
        cameraRenderState.orientation = camera.rotation();
        return cameraRenderState;
    }
}
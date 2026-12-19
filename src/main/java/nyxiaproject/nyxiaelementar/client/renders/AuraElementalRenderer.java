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

package nyxiaproject.nyxiaelementar.client.renders;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import nyxiaproject.nyxiaelementar.common.Global;
import org.joml.Matrix4f;

public class AuraElementalRenderer<T extends Entity> extends EntityRenderer<T, EntityRenderState> {
    private static final Identifier GLOW_TEXTURE =
            Identifier.fromNamespaceAndPath(Global.MOD_ID, "textures/entity/aura_glow.png");

    public AuraElementalRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.shadowRadius = 0.0F;
    }

    @Override
    public EntityRenderState createRenderState() {
        return new EntityRenderState();
    }

    @Override
    public void submit(
            EntityRenderState state,
            PoseStack poseStack,
            SubmitNodeCollector submitNodeCollector,
            CameraRenderState camera
    ) {
        poseStack.pushPose();
        poseStack.translate(0.0F, 0.25F, 0.0F);
        poseStack.rotate(camera.orientation);

        submitNodeCollector.submitCustomGeometry(
                poseStack,
                RenderTypes.entityTranslucent(GLOW_TEXTURE),
                (pose, consumer) -> {
                    Matrix4f matrix = pose.pose();
                    float size = 0.35F;
                    int r = 125;
                    int g = 211;
                    int b = 252;
                    int a = 170;

                    addQuadVertex(consumer, matrix, -size, -size, 0.0F, r, g, b, a, 0.0F, 1.0F);
                    addQuadVertex(consumer, matrix,  size, -size, 0.0F, r, g, b, a, 1.0F, 1.0F);
                    addQuadVertex(consumer, matrix,  size,  size, 0.0F, r, g, b, a, 1.0F, 0.0F);
                    addQuadVertex(consumer, matrix, -size,  size, 0.0F, r, g, b, a, 0.0F, 0.0F);
                }
        );

        poseStack.popPose();
        super.submit(state, poseStack, submitNodeCollector, camera);
    }

    private static void addQuadVertex(
            VertexConsumer consumer,
            Matrix4f matrix,
            float x,
            float y,
            float z,
            int r,
            int g,
            int b,
            int a,
            float u,
            float v
    ) {
        consumer.addVertex(matrix, x, y, z)
                .setColor(r, g, b, a)
                .setUv(u, v)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(15728880)
                .setNormal(0.0F, 1.0F, 0.0F);
    }
}

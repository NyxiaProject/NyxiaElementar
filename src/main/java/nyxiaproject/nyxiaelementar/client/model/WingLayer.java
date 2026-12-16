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

import com.geckolib.animatable.GeoAnimatable;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.renderer.base.GeoRenderer;
import com.geckolib.renderer.base.RenderPassInfo;
import com.geckolib.renderer.layer.GeoRenderLayer;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;

public class WingLayer<T extends GeoAnimatable,O,R extends GeoRenderState> extends GeoRenderLayer<T,O,R> {

    private final Identifier texture;
    private static final int FULL_BRIGHT = 0xF000F0;
    public WingLayer(GeoRenderer<T, O, R> renderer, Identifier texture) {
        super(renderer);
        this.texture = texture;
    }
    @Override
    public void submitRenderTask(@NonNull RenderPassInfo<R> renderPassInfo, @NonNull SubmitNodeCollector renderTasks){
        renderTasks.submitCustomGeometry(
                renderPassInfo.poseStack(),
                RenderTypes.entityTranslucentEmissive(this.texture),
                (pose, vertexConsumer) -> {
                    PoseStack poseStack = renderPassInfo.poseStack();
                    poseStack.pushPose();
                    poseStack.last().set(pose);

                    renderPassInfo.renderPosed(() -> renderPassInfo.model().render(
                            renderPassInfo,
                            vertexConsumer,
                            FULL_BRIGHT,
                            renderPassInfo.packedOverlay(),
                            0xFFFFFFFF
                    ));

                    poseStack.popPose();
                }
        );
    }
}

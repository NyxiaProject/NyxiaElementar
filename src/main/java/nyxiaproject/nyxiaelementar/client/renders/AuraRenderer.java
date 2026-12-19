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
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.SubmitCustomGeometryEvent;
import nyxiaproject.nyxiaelementar.common.ElementalSlots;
import nyxiaproject.nyxiaelementar.common.Global;
import nyxiaproject.nyxiaelementar.common.ItemsRegistries;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

@EventBusSubscriber(modid = Global.MOD_ID, value = Dist.CLIENT)
public class AuraRenderer {
    private static final int BASE_RGB = 0xd946ef;
    private static final int FULL_BRIGHT = 0xF000F0;
    private static final Identifier LIGHT_SPRITE =
            Identifier.fromNamespaceAndPath(Global.MOD_ID, "textures/effect/wing_light_glow.png");
    @SubscribeEvent
    public static void onSubmitCustomGeometry(SubmitCustomGeometryEvent event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null) {
            return;
        }

        // Posição da câmera no mundo a partir da matriz de view/rotação disponível no render state

        Vec3 cameraPos = mc.gameRenderer.gameRenderState().levelRenderState.cameraRenderState.pos;

        Quaternionf cameraRotation = mc.gameRenderer.gameRenderState().levelRenderState.cameraRenderState.orientation;
        float partialTick = mc.getDeltaTracker().getGameTimeDeltaPartialTick(true);

        PoseStack poseStack = new PoseStack();
        SubmitNodeCollector renderTasks = event.getSubmitNodeCollector();

        boolean firstPerson = mc.options.getCameraType().isFirstPerson();

        GameType gamemode = mc.player != null ? mc.player.gameMode() : GameType.SPECTATOR;

        for (Player player : mc.level.players()) {
            boolean ignore = false;
            //se for o localplayer
            if(mc.player == player){
                //se estiver em terceira pessoa
                if(firstPerson || gamemode.equals(GameType.SPECTATOR)){
                    ignore = true;
                }
            }

            if(ignore)continue;
            if (hasWingEquipped(player)) {
                AuraRenderer.renderAmbientGlow(
                        player,
                        cameraPos,
                        poseStack,
                        renderTasks,
                        partialTick
                );
            }
        }
    }
    private static boolean hasWingEquipped(Player player) {
        // Substitua pela sua verificação real do Curio/item da asa equipada
        ItemStack item = ItemsRegistries.getItemCurios(player, ElementalSlots.ELEMENTAL);

        return item != null;
    }
    public static void renderAmbientGlow(
            Player player,
            Vec3 cameraPos,
            PoseStack poseStack,
            SubmitNodeCollector renderTasks,
            float partialTick) {

        double x = player.xOld + (player.getX() - player.xOld) * partialTick - cameraPos.x;
        double y = player.yOld + (player.getY() - player.yOld) * partialTick - cameraPos.y + 1.0D;
        double z = player.zOld + (player.getZ() - player.zOld) * partialTick - cameraPos.z;

        int stacks = 10;
        int sectors = 14;


        float time = player.tickCount + partialTick;
        /*
         * frequency
         * quanto maior o valor mais rapido e energetico é a pulsação
         * */
        float frequency = 0.12F;

        float pulse = 0.5F + 0.5F * (float) Math.sin(time * frequency);
        float minRadius = 1.5F;
        float maxRadius = 2.0F;
        float radius = minRadius + Math.round((maxRadius - minRadius) * pulse);
        int minAlpha = 0x25;
        int maxAlpha = 0x50;
        int alpha = minAlpha + Math.round((maxAlpha - minAlpha) * pulse);
        int argbColor = ((alpha & 0xFF) << 24) | BASE_RGB;

        poseStack.pushPose();
        poseStack.translate(x, y, z);

        renderTasks.submitCustomGeometry(
                poseStack,
                RenderTypes.entityTranslucentEmissive(LIGHT_SPRITE),
                (pose, vertexConsumer) -> {
                    Matrix4f matrix = pose.pose();

                    for (int i = 0; i < stacks; i++) {
                        double lat0 = Math.PI * (-0.5 + (double) i / stacks);
                        double z0 = Math.sin(lat0);
                        double zr0 = Math.cos(lat0);

                        double lat1 = Math.PI * (-0.5 + (double) (i + 1) / stacks);
                        double z1 = Math.sin(lat1);
                        double zr1 = Math.cos(lat1);

                        float v0 = (float) i / stacks;
                        float v1 = (float) (i + 1) / stacks;

                        for (int j = 0; j < sectors; j++) {
                            double lng0 = 2.0 * Math.PI * (double) j / sectors;
                            double x0 = Math.cos(lng0);
                            double y0 = Math.sin(lng0);

                            double lng1 = 2.0 * Math.PI * (double) (j + 1) / sectors;
                            double x1 = Math.cos(lng1);
                            double y1 = Math.sin(lng1);

                            float u0 = (float) j / sectors;
                            float u1 = (float) (j + 1) / sectors;

                            float px0 = (float) (x0 * zr0) * radius;
                            float py0 = (float) z0 * radius;
                            float pz0 = (float) (y0 * zr0) * radius;

                            float px1 = (float) (x1 * zr0) * radius;
                            float py1 = (float) z0 * radius;
                            float pz1 = (float) (y1 * zr0) * radius;

                            float px2 = (float) (x1 * zr1) * radius;
                            float py2 = (float) z1 * radius;
                            float pz2 = (float) (y1 * zr1) * radius;

                            float px3 = (float) (x0 * zr1) * radius;
                            float py3 = (float) z1 * radius;
                            float pz3 = (float) (y0 * zr1) * radius;

                            vertexConsumer.addVertex(matrix, px0, py0, pz0)
                                    .setColor(argbColor).setUv(u0, v0).setOverlay(0).setLight(FULL_BRIGHT).setNormal(0.0F, 1.0F, 0.0F);
                            vertexConsumer.addVertex(matrix, px1, py1, pz1)
                                    .setColor(argbColor).setUv(u1, v0).setOverlay(0).setLight(FULL_BRIGHT).setNormal(0.0F, 1.0F, 0.0F);
                            vertexConsumer.addVertex(matrix, px2, py2, pz2)
                                    .setColor(argbColor).setUv(u1, v1).setOverlay(0).setLight(FULL_BRIGHT).setNormal(0.0F, 1.0F, 0.0F);
                            vertexConsumer.addVertex(matrix, px3, py3, pz3)
                                    .setColor(argbColor).setUv(u0, v1).setOverlay(0).setLight(FULL_BRIGHT).setNormal(0.0F, 1.0F, 0.0F);
                        }
                    }
                }
        );

        poseStack.popPose();
    }
}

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

package nyxiaproject.nyxiaelementar.client.hud;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.event.RenderGuiLayerEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import nyxiaproject.nyxiaelementar.common.Global;


@EventBusSubscriber(modid = Global.MOD_ID,value = Dist.CLIENT)
public class ElementalHudEvents {
    public static final Identifier GUI_LAYER_MOD = Identifier.fromNamespaceAndPath(Global.MOD_ID,"gui_layer_mod");

    @SubscribeEvent
    public static void onRenderGuiLayerPre(RenderGuiLayerEvent.Pre event){
        if(event.getName().equals(VanillaGuiLayers.FOOD_LEVEL) || event.getName().equals(VanillaGuiLayers.PLAYER_HEALTH) || event.getName().equals(VanillaGuiLayers.ARMOR_LEVEL)){
            event.setCanceled(true);
        }
    }
    @SubscribeEvent
    public static void onRenderGuiLayers(RegisterGuiLayersEvent event){
        register(event,VanillaGuiLayers.FOOD_LEVEL,Identifier.fromNamespaceAndPath(Global.MOD_ID,"food"),ElementalHud::extractFoodLevel);
        register(event,VanillaGuiLayers.PLAYER_HEALTH,Identifier.fromNamespaceAndPath(Global.MOD_ID,"heart"),ElementalHud::extractHealthLevel);
        register(event,VanillaGuiLayers.ARMOR_LEVEL,Identifier.fromNamespaceAndPath(Global.MOD_ID,"armor"),ElementalHud::extractArmorLevel);

        register(event,VanillaGuiLayers.HOTBAR,GUI_LAYER_MOD, nyxiaproject.nyxiaelementar.client.hud.ElementalHud::extractEnergyManaLevel);
        register(event,GUI_LAYER_MOD,Identifier.fromNamespaceAndPath(Global.MOD_ID,"mana_energy"),ElementalHud::extractManaHotbar);

    }
    @FunctionalInterface
    public interface ExtractLevel{
        void get(GuiGraphicsExtractor guiGraphics, LocalPlayer localPlayer);
    }
    private static void register(RegisterGuiLayersEvent event,Identifier identifier,Identifier id,ExtractLevel extractLevel){
        event.registerAbove(
                identifier,
                id,((guiGraphics, deltaTracker) -> {
                    Minecraft mc = Minecraft.getInstance();
                    if(mc.player != null){
                        extractLevel.get(guiGraphics,mc.player);
                    }
                })
        );
    }
}

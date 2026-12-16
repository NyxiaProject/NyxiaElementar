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

import com.geckolib.renderer.GeoObjectRenderer;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.renderer.base.RenderPassInfo;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import nyxiaproject.nyxiaelementar.client.WingDataTickets;
import nyxiaproject.nyxiaelementar.common.Global;
import org.jspecify.annotations.NonNull;

import java.util.HashMap;
import java.util.Map;

public class WingGeoRenderer extends GeoObjectRenderer<WingGeoAnimatable, ItemStack, GeoRenderState.Impl> {

    private Map<WingDataTickets,Boolean> mapCacheDataTickets = new HashMap<>();

    public WingGeoRenderer() {
        super(new WingModel());
        this.withRenderLayer(
                new WingLayer<>(
                        this,
                        Identifier.fromNamespaceAndPath(Global.MOD_ID,"textures/item/mana-wing.png")
                )
        );
    }
    public void setCacheState(WingDataTickets wingDataTickets,boolean cacheState) {
        this.mapCacheDataTickets.put(wingDataTickets,cacheState);
    }
    @Override
    public void addRenderData(
            WingGeoAnimatable animatable,ItemStack stack,GeoRenderState.Impl renderState,float a
    ) {
        for(WingDataTickets dataTickets:this.mapCacheDataTickets.keySet()){
            boolean value = this.mapCacheDataTickets.get(dataTickets);
            renderState.addGeckolibData(dataTickets.getValue(),value);
        }
    }

    @Override
    public void adjustRenderPose(@NonNull RenderPassInfo<GeoRenderState.Impl> renderPassInfo) {
        // Evita o translate(0.5F, 0.51F, 0.5F) padrão de bloco/objeto no mundo
        // quando já estamos posicionados no corpo do jogador.
    }
}

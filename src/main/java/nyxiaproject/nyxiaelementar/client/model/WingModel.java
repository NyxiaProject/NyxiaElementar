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

import com.geckolib.model.GeoModel;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.resources.Identifier;
import nyxiaproject.nyxiaelementar.common.Global;
import org.jspecify.annotations.NonNull;

public class WingModel extends GeoModel<WingGeoAnimatable> {
    public static final String WING = "mana-wing";
    @Override
    public @NonNull Identifier getModelResource(@NonNull GeoRenderState geoRenderState) {
        return Identifier.fromNamespaceAndPath(Global.MOD_ID,WING);
    }

    @Override
    public @NonNull Identifier getTextureResource(@NonNull GeoRenderState geoRenderState) {
        return Identifier.fromNamespaceAndPath(Global.MOD_ID,"textures/item/" + WING + ".png");
    }

    @Override
    public @NonNull Identifier getAnimationResource(WingGeoAnimatable animatable) {
        return Identifier.fromNamespaceAndPath(Global.MOD_ID, WING);
    }
}
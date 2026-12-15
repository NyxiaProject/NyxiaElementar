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

package nyxiaproject.nyxiaelementar.common.items;

import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import nyxiaproject.nyxiaelementar.common.Global;
import top.theillusivec4.curios.api.CurioAttributeModifiers;

import net.minecraft.world.entity.ai.attributes.Attribute;

public class ItemAttributes{
    private final CurioAttributeModifiers.Builder builder;
    private ItemAttributes(){
        this.builder = CurioAttributeModifiers.builder();
    }

    public ItemAttributes addAttribute(Holder<Attribute> attributeModifier, double amount){
        String path = attributeModifier.unwrapKey()
                .map(key -> key.registry().getPath())
                .orElse("unknown");
        this.builder.addModifier(
                attributeModifier,
                new AttributeModifier(
                        Identifier.fromNamespaceAndPath(Global.MOD_ID,path + "_modifier"),
                        amount,
                        AttributeModifier.Operation.ADD_VALUE
                )
        );
        return this;
    }
    public CurioAttributeModifiers build(){
        return this.builder.build();
    }
    public static ItemAttributes of(){
        return new ItemAttributes();
    }
}
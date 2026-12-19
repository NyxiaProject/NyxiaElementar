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

package nyxiaproject.nyxiaelementar.client;

import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import nyxiaproject.nyxiaelementar.common.Global;

public enum KeyCategories {
    NYXIA_ELEMENTAL;
    private final String NAME;
    private KeyMapping.Category REGISTRY;
    KeyCategories(){
        this.NAME = this.name().toLowerCase();
    }
    public KeyMapping.Category get(){
        if(this.REGISTRY == null){
            this.register();
        }
        return this.REGISTRY;
    }
    private void register(){
        this.REGISTRY = new KeyMapping.Category(
                Identifier.fromNamespaceAndPath(Global.MOD_ID,this.NAME)
        );
    }
    public static void registers(){
        for(KeyCategories category:KeyCategories.values()){
            category.register();
        }
    }
}


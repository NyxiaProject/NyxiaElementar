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

package nyxiaproject.nyxiaelementar.server.tags;

import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import nyxiaproject.nyxiaelementar.common.ItemsRegistries;

import java.awt.desktop.PreferencesEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

public class TagBuilder<T> {
    private final List<ItemsRegistries> list = new ArrayList<>();

    private final TagKey<T> tagKey;
    public TagBuilder(ResourceKey<? extends Registry<T>> resourceKey,String namespace,String path){
        this.tagKey = TagKey.create(
                resourceKey, Identifier.fromNamespaceAndPath(namespace,path)
        );
    }
    public TagKey<T> tagKey(){
        return this.tagKey;
    }
    public void addItem(ItemsRegistries... itemsRegistries){
        this.list.addAll(List.of(itemsRegistries));
    }
    public interface Callback{
        void apply(ItemsRegistries itemsRegistries);
    }
    public void iterator(Callback callback){
        for(ItemsRegistries itemsRegistries:list){
            callback.apply(itemsRegistries);
        }
    }
}

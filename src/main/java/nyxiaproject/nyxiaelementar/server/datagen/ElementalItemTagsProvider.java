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

package nyxiaproject.nyxiaelementar.server.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import nyxiaproject.nyxiaelementar.common.ItemsRegistries;
import nyxiaproject.nyxiaelementar.common.datagen.CuriosDatagenProvider;

import java.util.concurrent.CompletableFuture;

public class ElementalItemTagsProvider extends ItemTagsProvider {
    public ElementalItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, String modId) {
        super(output, lookupProvider, modId);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        // Crie a Tag apontando para o namespace do Curios ("curios") e o nome do seu slot (ex: "mana_ring")
        TagKey<Item> curioSlotTag = TagKey.create(
                net.minecraft.core.registries.Registries.ITEM,
                Identifier.fromNamespaceAndPath("curios", CuriosDatagenProvider.SLOT_MANA_ELEMENTAL)
        );

        // Adiciona a mana_stone dentro da tag do slot do Curios
        for(ItemsRegistries item:ItemsRegistries.values()){
            this.tag(curioSlotTag).add(item.registry.key());
        }
    }
}

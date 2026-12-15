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

package nyxiaproject.nyxiaelementar.client.datagen;

import net.minecraft.client.color.item.ItemTintSource;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import nyxiaproject.nyxiaelementar.common.Global;
import nyxiaproject.nyxiaelementar.common.ItemsRegistries;
import org.jspecify.annotations.NonNull;

public class ElementalModelProvider extends ModelProvider {
    public ElementalModelProvider(PackOutput output) {
        super(output, Global.MOD_ID);
        Global.info("rodando datagen client");
    }

    private static final Material texture_base = new Material(
            Identifier.fromNamespaceAndPath(Global.MOD_ID, "item/mana_stone_base")
    );
    @Override
    protected void registerModels(@NonNull BlockModelGenerators blockModelGenerators, @NonNull ItemModelGenerators itemModelGenerator) {
        for (ItemsRegistries manaItem : ItemsRegistries.values()) {
            Item item = manaItem.registry.get();

            Identifier modelLocation = ModelTemplates.FLAT_ITEM.create(
                    item,
                    TextureMapping.layer0(texture_base),
                    itemModelGenerator.modelOutput
            );

            ItemTintSource tint = ItemModelUtils.constantTint(0xFF16e784);
            itemModelGenerator.itemModelOutput.accept(
                    item,
                    ItemModelUtils.tintedModel(modelLocation, tint)
            );
        }
    }
}

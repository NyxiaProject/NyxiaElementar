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

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;
import nyxiaproject.nyxiaelementar.common.CreativeInventoryTabs;
import nyxiaproject.nyxiaelementar.common.ElementalSlots;
import nyxiaproject.nyxiaelementar.common.ItemsRegistries;
import nyxiaproject.nyxiaelementar.common.items.ElementalAttributes;

public class ElementalLanguageProvider extends LanguageProvider {
    public ElementalLanguageProvider(PackOutput output, String modid, String locale) {
        super(output, modid, locale);
    }

    @Override
    protected void addTranslations() {
        this.add("advancement.nyxia_elementar.craft_elemental_stone.title","Poderes mágicos");
        this.add("advancement.nyxia_elementar.craft_elemental_stone.description","Fabrique sua primeira Pedra Elemental numa bancada de trabalho");
        for(ItemsRegistries item:ItemsRegistries.values()){
            this.addItem(item.registry,item.TRANSLATABLE_PT_BR);
        }
        for(ElementalAttributes attribute:ElementalAttributes.values()){
            this.add("attribute." + attribute.attribute().getId().toLanguageKey(),attribute.NAME_PTBR);
        }
        for(CreativeInventoryTabs tab:CreativeInventoryTabs.values()){
            this.add(tab.TRANSLATABLE,tab.NAME_PTBR);
        }
    }
}

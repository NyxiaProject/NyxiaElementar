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

package nyxiaproject.nyxiaelementar.common.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import nyxiaproject.nyxiaelementar.common.ElementalSlots;
import nyxiaproject.nyxiaelementar.common.Global;
import top.theillusivec4.curios.api.CuriosDataProvider;
import top.theillusivec4.curios.api.common.DropRule;

import java.util.concurrent.CompletableFuture;

public class CuriosDatagenProvider extends CuriosDataProvider {
    public static final String SLOT_MANA_ELEMENTAL = "elemental";

    public CuriosDatagenProvider(String modId, PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(modId, output, registries);
        Global.info("rodando datagen curiosAPI");
    }

    @Override
    public void generate(HolderLookup.Provider registries) {
        for (ElementalSlots slot : ElementalSlots.values()) {
            this.createSlot(slot.ID)
                    .size(1)
                    .order(slot.ORDER)
                    .dropRule(slot.DROOP)
                    .icon(Identifier.fromNamespaceAndPath(Global.MOD_ID, "slot/" + slot.ID));

            this.createEntities(slot.ID)
                    .addPlayer()
                    .addSlots(slot.ID);
        }
    }
}

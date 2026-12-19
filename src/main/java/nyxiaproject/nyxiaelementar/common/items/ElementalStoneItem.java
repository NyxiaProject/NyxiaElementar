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

import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.CustomData;
import nyxiaproject.nyxiaelementar.common.ElementalSlots;
import top.theillusivec4.curios.api.CurioAttributeModifiers;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import java.util.function.Supplier;

public class ElementalStoneItem extends ItemCurios {
    public static final Supplier<Properties> PROPERTIES = () ->
            new Item.Properties()
                    .rarity(Rarity.EPIC)
                    .stacksTo(1)
                    .component(ElementalAttributes.LEVEL_MANA.component(),1)
                    .component(ElementalAttributes.MAX_ENERGY.component(),10);
    public final int maxHealthAdd = 92;
    public ElementalStoneItem(Properties properties) {
        super(properties);
        this.setCurioSlot(ElementalSlots.ELEMENTAL);
    }

    @Override
    public CurioAttributeModifiers getDefaultCurioAttributeModifiers(ItemStack stack) {
        int maxEnergy = stack.getOrDefault(ElementalAttributes.MAX_ENERGY.component(),0);
        int level     = stack.getOrDefault(ElementalAttributes.LEVEL_MANA.component(),1);

        return ItemAttributes.of()
                .addAttribute(ElementalAttributes.MAX_ENERGY.attribute(),maxEnergy)
                .addAttribute(ElementalAttributes.LEVEL_MANA.attribute(),level)
                .build();

    }
    @Override
    public void onUnequip(SlotContext slotContext,ItemStack newStack,ItemStack stack){
        super.onUnequip(slotContext,newStack,stack);
    }

    @Override
    public boolean canUnequip(SlotContext slotContext, ItemStack stack){
        return super.canUnequip(slotContext,stack);
    }
}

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

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.EventBusSubscriber;
import nyxiaproject.nyxiaelementar.common.Global;


import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.ai.attributes.Attribute;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeModificationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
@EventBusSubscriber(modid = Global.MOD_ID)
public enum ElementalAttributes {
    ENERGY(0,0,"Energia de Mana"),
    MAX_ENERGY(0,0,"Máximo de Mana");

    public static final DeferredRegister<Attribute> ATTRIBUTES = DeferredRegister.create(Registries.ATTRIBUTE,Global.MOD_ID);

    public DeferredHolder<Attribute,Attribute> ATTRIBUTE;
    public final double value;
    public final double valueMin;
    public final double valueMax;
    public final String NAME_PTBR;

    ElementalAttributes(double value,double valueMin,String namePtBr){
        this.value = value;
        this.valueMin = valueMin;
        this.valueMax = 1_000_000_0D;
        this.NAME_PTBR = namePtBr;
    }
    public void register(IEventBus event){
        String name = this.name().toLowerCase();
        this.ATTRIBUTE = ATTRIBUTES.register(name,() -> new RangedAttribute("attribute." + Global.MOD_ID + "." + name,this.value,this.valueMin,this.valueMax).setSyncable(true));
    }
    public static void registers(IEventBus event){
        for(ElementalAttributes attribute:values()){
            attribute.register(event);
        }
        ATTRIBUTES.register(event);
    }
    public static void apply(EntityAttributeModificationEvent event){
        for(ElementalAttributes attribute:values()){
            if(attribute.ATTRIBUTE == null){
                Global.error("o atrubuto " + attribute.name() + " nao foi registrado corretamente");
                continue;
            }
            event.add(EntityTypes.PLAYER,attribute.ATTRIBUTE);
        }
    }
    @SubscribeEvent
    public static void onEntityAttributeModification(EntityAttributeModificationEvent event){
        ElementalAttributes.apply(event);
    }
}

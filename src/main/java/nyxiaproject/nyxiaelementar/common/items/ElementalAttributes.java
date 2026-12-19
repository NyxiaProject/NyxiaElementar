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

import com.mojang.serialization.Codec;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.network.codec.ByteBufCodecs;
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
    LEVEL_MANA(0,0,"Nível de Mana"),
    ENERGY(0,0,"Energia de Mana"),
    MAX_ENERGY(0,0,"Máximo de Mana"),
    FLY_MODE(-1,-1,"Modo de voo"),
    FLY_SPEED(0,0,"Velocidade de voo"),
    FLY_MULTIPLICATE_SPEED(1,0,"Multiplicador da velocidade de voo");

    public static final DeferredRegister<Attribute> ATTRIBUTES = DeferredRegister.create(Registries.ATTRIBUTE,Global.MOD_ID);
    public static final DeferredRegister.DataComponents DATA_COMPONENTS = DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE,Global.MOD_ID);

    private DeferredHolder<Attribute,Attribute> ATTRIBUTE;
    private DeferredHolder<DataComponentType<?>,DataComponentType<Integer>> COMPONENT;

    public final double value;
    public final double valueMin;
    public final double valueMax;
    public final String NAME_PTBR;

    ElementalAttributes(double value,double valueMin,String namePtBr){
        this(value,valueMin,1_000_000_0D,namePtBr);
    }
    ElementalAttributes(double value,double valueMin,double valueMax,String namePtBr){
        this.value = value;
        this.valueMin = valueMin;
        this.valueMax = valueMax;
        this.NAME_PTBR = namePtBr;
    }
    public DeferredHolder<Attribute,Attribute> attribute(){
        return ATTRIBUTE;
    }
    public DeferredHolder<DataComponentType<?>,DataComponentType<Integer>> component(){
        return COMPONENT;
    }
    public void register(IEventBus event){
        String name = this.name().toLowerCase();
        this.ATTRIBUTE = ATTRIBUTES.register(name,() -> new RangedAttribute("attribute." + Global.MOD_ID + "." + name,this.value,this.valueMin,this.valueMax).setSyncable(true));
        this.COMPONENT = DATA_COMPONENTS.registerComponentType(name,integerBuilder -> integerBuilder.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.INT));
    }
    public static void registers(IEventBus event){
        for(ElementalAttributes attribute:values()){
            attribute.register(event);
        }
        ATTRIBUTES.register(event);
        DATA_COMPONENTS.register(event);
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

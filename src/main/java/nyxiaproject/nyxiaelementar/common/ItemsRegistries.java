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

package nyxiaproject.nyxiaelementar.common;

import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import nyxiaproject.nyxiaelementar.common.items.ElementalStoneItem;
import nyxiaproject.nyxiaelementar.common.items.ItemAttributes;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.type.capability.ICurioItem;
import top.theillusivec4.curios.api.type.inventory.ICurioStacksHandler;
import top.theillusivec4.curios.api.type.inventory.IDynamicStackHandler;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

import static net.minecraft.data.AtlasIds.ITEMS;

public enum ItemsRegistries {
    ELEMENTAL_STONE(ElementalStoneItem::new,ElementalStoneItem.PROPERTIES,"Pedra Elemental");

    public final String TRANSLATABLE_PT_BR;
    public final Function<Item.Properties, nyxiaproject.nyxiaelementar.common.items.Item> SUPPLIER_ITEM;
    public final Supplier<Item.Properties> SUPPLIER_PROPERTIES;

    public DeferredItem<Item> registry;

    public static final DeferredRegister.Items REGISTER = DeferredRegister.createItems(Global.MOD_ID);

    ItemsRegistries(Function<Item.Properties, nyxiaproject.nyxiaelementar.common.items.Item> supplierItem, Supplier<Item.Properties> propertiesSupplier,String translatablePtBr){
        this.SUPPLIER_ITEM = supplierItem;
        this.SUPPLIER_PROPERTIES = propertiesSupplier;
        this.TRANSLATABLE_PT_BR = translatablePtBr;
    }
    public boolean isCuriosItem(){
        return this.SUPPLIER_ITEM instanceof ICurioItem;
    }

    public static ItemsRegistries findItem(ItemStack itemStack){
        for(ItemsRegistries itemsRegistries:values()){
            if(itemStack.is(itemsRegistries.registry.asItem())){
                return itemsRegistries;
            }
        }
        return null;
    }
    public static ItemStack getItemCurios(Player player, Item requiredItem, String slotId) {
        if (player == null || requiredItem == null || slotId == null || slotId.isEmpty()) {
            return null;
        }

        return CuriosApi.getCuriosInventory(player)
                .flatMap(handler -> handler.getStacksHandler(slotId))
                .map(stacksHandler -> {
                    IDynamicStackHandler stacks = stacksHandler.getStacks();
                    for (int i = 0; i < stacks.getSlots(); i++) {
                        ItemStack stack = stacks.getStackInSlot(i);
                        if (!stack.isEmpty() && stack.is(requiredItem)) {
                            return stack;
                        }
                    }
                    return null;
                })
                .orElse(null);
    }
    public static ItemStack getItemCurios(Player player,ElementalSlots elementalSlot){
        for(ItemsRegistries itemsRegistries:values()){
            ItemStack itemStack = getItemCurios(player,itemsRegistries.registry.get(),elementalSlot.ID);
            if(itemStack != null){
                return itemStack;
            }
        }
        return null;
    }
    public static List<ItemStack> getItems(){
        List<ItemStack> itemStack = new ArrayList<>();
        for(ItemsRegistries itemsRegistries:ItemsRegistries.values()){
            itemStack.add(itemsRegistries.registry.toStack());
        }
        return itemStack;
    }
    public static int findSlotIndex(ICurioStacksHandler stacksHandler, Item targetItem) {
        if (stacksHandler == null) {
            return -1;
        }
        IDynamicStackHandler stacks = stacksHandler.getStacks();
        int slotCount = stacks.getSlots();
        if (slotCount <= 0) {
            return -1;
        }

        int firstEmpty = -1;

        for (int i = 0; i < slotCount; i++) {
            ItemStack stack = stacks.getStackInSlot(i);
            if (stack.isEmpty()) {
                if (firstEmpty == -1) {
                    firstEmpty = i;
                }
            } else if (targetItem != null && stack.is(targetItem)) {
                return i; // 1º: já tem o item
            }
        }

        if (firstEmpty != -1) {
            return firstEmpty; // 2º: está vazio
        }

        return 0; // 3º: todos ocupados por outros itens (ou troque por -1 se quiser sinalizar sem vaga/item)
    }
    public static boolean setItemInCuriosSlot(Player player, String slotId, ItemStack stack) {
        if (player == null || slotId == null || slotId.isEmpty() || stack == null) {
            return false;
        }

        return CuriosApi.getCuriosInventory(player)
                .flatMap(handler -> handler.getStacksHandler(slotId))
                .map(stacksHandler -> {
                    IDynamicStackHandler stacks = stacksHandler.getStacks();
                    ItemStack itemStack = stack.copy();
                    int index = findSlotIndex(stacksHandler,itemStack.getItem());
                    stacks.setStackInSlot(index, itemStack);
                    return true;
                })
                .orElse(false);
    }
    public void builder(){
        this.registry = REGISTER.registerItem(name().toLowerCase(),this.SUPPLIER_ITEM,this.SUPPLIER_PROPERTIES);
    }
    public static void register(IEventBus event){
        for(ItemsRegistries itemsRegistries:values()){
            itemsRegistries.builder();
        }
        REGISTER.register(event);
        //ATTRIBUTES.register(event);
    }
}

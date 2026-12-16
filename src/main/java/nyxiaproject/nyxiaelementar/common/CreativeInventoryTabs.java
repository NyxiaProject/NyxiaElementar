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

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.function.Supplier;

public enum CreativeInventoryTabs {

    MYSTICAL(ItemsRegistries.ELEMENTAL_STONE.registry::toStack,ItemsRegistries::getItems,"Misticos");
    public static DeferredRegister<CreativeModeTab> REGISTER;

    public DeferredHolder<CreativeModeTab,CreativeModeTab> REGISTRY;
    public final Supplier<ItemStack> ICON;
    public final Supplier<List<ItemStack>> LIST_ITEM_SUPPLIER;
    public final String NAME_PTBR;

    public final String NAME;
    public final String TRANSLATABLE;

    CreativeInventoryTabs(Supplier<ItemStack> icon,String namePtBr){
        this(icon,List::of,namePtBr);
    }
    CreativeInventoryTabs(Supplier<ItemStack> icon, Supplier<List<ItemStack>> listItemSupplier,String namePtBr){
        this.ICON = icon;
        this.LIST_ITEM_SUPPLIER = listItemSupplier;
        this.NAME_PTBR = namePtBr;
        this.NAME = name().toLowerCase();
        this.TRANSLATABLE = "itemGroup." + Global.MOD_ID + "." + this.NAME;
    }

    private void builder(){
        this.REGISTRY = REGISTER.register(this.NAME,() -> CreativeModeTab.builder()
                .title(Component.translatable(this.TRANSLATABLE))
                .icon(ICON)
                .displayItems(((itemDisplayParameters, output) -> {
                    List<ItemStack> items = LIST_ITEM_SUPPLIER.get();
                    for(ItemStack item:items){
                        output.accept(item);
                    }
                }))
                .build()
        );
    }
    public static void register(IEventBus event){
        REGISTER = DeferredRegister.create(Registries.CREATIVE_MODE_TAB,Global.MOD_ID);
        for(CreativeInventoryTabs manaCreativeTabs:values()){
            manaCreativeTabs.builder();
        }
        REGISTER.register(event);
    }
}

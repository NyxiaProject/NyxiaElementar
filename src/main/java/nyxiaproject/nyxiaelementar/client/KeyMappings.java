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

package nyxiaproject.nyxiaelementar.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import nyxiaproject.nyxiaelementar.common.Global;

@EventBusSubscriber(modid = Global.MOD_ID,value = Dist.CLIENT)
public enum KeyMappings {
    FLY_MODE(KeyCategories.NYXIA_ELEMENTAL, InputConstants.KEY_R),
    FLY_UP(KeyCategories.NYXIA_ELEMENTAL,InputConstants.KEY_SPACE),
    FLY_DOWN(KeyCategories.NYXIA_ELEMENTAL,InputConstants.KEY_LSHIFT),
    FLY_HARD(KeyCategories.NYXIA_ELEMENTAL,InputConstants.KEY_W);

    public final String NAME;
    public final KeyCategories CATEGORY;
    private KeyMapping keyMapping;
    private boolean is_down = false;
    public final int KEY;
    //supplier
    private SupplierIsDownOrUp supplierIsDown = (player,keyMappings) -> {};
    private SupplierIsDownOrUp supplierIsDownPress = (player, keyMappings) -> {};

    private SupplierIsDownOrUp supplierIsUp   = (player,keyMappings) -> {};
    private SupplierIsDownOrUp supplierIsUpPress = (player, keyMappings) -> {};
    @FunctionalInterface
    public interface SupplierIsDownOrUp{
        void get(Player player,KeyMappings keyMappings);
    }
    KeyMappings(KeyCategories keyCategory,int key){
        this.CATEGORY = keyCategory;
        this.NAME     = this.name().toLowerCase();
        this.KEY = key;
    }
    public void onDown(SupplierIsDownOrUp supplier){
        this.supplierIsDown = supplier;
    }
    public void onDownPress(SupplierIsDownOrUp supplier){
        this.supplierIsDownPress = supplier;
    }
    public void onUpPress(SupplierIsDownOrUp supplier){
        this.supplierIsUpPress = supplier;
    }
    public void onUp(SupplierIsDownOrUp supplier){
        this.supplierIsUp = supplier;
    }
    public boolean isDown(){
        return this.is_down;
    }
    public KeyMapping get(){
        if(this.keyMapping == null){
            this.register();
        }
        return this.keyMapping;
    }

    private void register(){
        this.keyMapping = new KeyMapping(
                String.format("key.%s.%s", Global.MOD_ID,this.NAME),
                this.KEY,
                this.CATEGORY.get()
        );
    }

    public void tick(ClientTickEvent.Post event, Player player){
        //foi precionado
        if(this.keyMapping.isDown()){
            this.supplierIsDownPress.get(player,this);
            //so executa se nao foi precionado antes
            if(!this.is_down) {
                this.supplierIsDown.get(player,this);
                this.is_down = true;
            }
        }else {
            this.supplierIsUpPress.get(player,this);
            //tecla foi solta
            if(this.is_down) {
                this.supplierIsUp.get(player,this);
                this.is_down = false;
            }
        }
    }
    @SubscribeEvent
    public static void onRegisterKeyMappings(RegisterKeyMappingsEvent event){
        RegisterKeys.registerKeys();
        for(KeyCategories keyCategories:KeyCategories.values()){
            event.registerCategory(keyCategories.get());
        }
        for(KeyMappings keyMappings:values()){
            event.register(keyMappings.get());
        }
    }
}
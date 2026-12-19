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

package nyxiaproject.nyxiaelementar.server;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.NeoForgeMod;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import nyxiaproject.nyxiaelementar.common.Abilities;
import nyxiaproject.nyxiaelementar.common.EntitiesRegistries;
import nyxiaproject.nyxiaelementar.common.entities.AuraElementalEntity;
import nyxiaproject.nyxiaelementar.common.items.ElementalAttributes;
import nyxiaproject.nyxiaelementar.common.networking.Payloads;

public class ServerAbilities extends Abilities {
    public void onPlayerDeath(ServerPlayer player, LivingDeathEvent event){
        ItemStack itemElem = getItemElemental(player);
        if(itemElem == null)return;

        ServerLevel serverLevel = player.level();
        int level = getAttribute(itemElem,ElementalAttributes.LEVEL_MANA);
        if(level >= 1) {
            //diminui dois niveis
            itemElem.set(ElementalAttributes.LEVEL_MANA.component(), Math.max(0,level - 2));

            //deixa uma mana derramada
            AuraElementalEntity entity = EntitiesRegistries.AURA_ELEMENTAL.registry().get().create(serverLevel, EntitySpawnReason.COMMAND);
            if (entity != null) {
                entity.setPos(player.getX(), player.getY(), player.getZ());
                serverLevel.addFreshEntity(entity);
            }
        }
    }
    public void remEnergy(AttributeInstance attr,double value){
        attr.setBaseValue(attr.getValue() - value);
    }
    public void setGravity(Player player,double value){
        AttributeInstance gravity = player.getAttribute(Attributes.GRAVITY);
        assert gravity != null;

        gravity.setBaseValue(value);
    }
    public void toggleFly(ServerPlayer player,boolean enabled){
        AttributeInstance fly_mode = player.getAttribute(ElementalAttributes.FLY_MODE.attribute());
        AttributeInstance gravity  = player.getAttribute(Attributes.GRAVITY);
        assert fly_mode != null && gravity != null;
        fly_mode.setBaseValue(enabled ? 0 : -1);

        if(!enabled){
            gravity.setBaseValue(0.08);
        }
    }
    public void toggleFly(ServerPlayer player){
        toggleFly(player,!isFlyEnabled(player));
    }
    public void handlersRegister(){
        Payloads.TOGGLE_FLIGHT_MODE.setHandler(player -> {
            if(this.isEquipped(player) && this.canFly(player)) {
                this.toggleFly(player);
                if (this.isFlyEnabled(player)) {
                    AttributeInstance gravity = player.getAttribute(Attributes.GRAVITY);
                    assert gravity != null;
                    gravity.setBaseValue(0.01);
                }
            }
        });
        Payloads.FLY_UP.setHandler(player -> {
            if(this.isEquipped(player) && this.canFly(player)) {
                AttributeInstance gravity = player.getAttribute(Attributes.GRAVITY);
                assert gravity != null;

                gravity.setBaseValue(-this.getNextGravity(player));
            }
        });
        Payloads.FLY_FLOAT.setHandler(player -> {
            if(this.isEquipped(player)) {
                AttributeInstance gravity = player.getAttribute(Attributes.GRAVITY);
                assert gravity != null;
                gravity.setBaseValue(0);
                player.resetFallDistance();
            }
        });
        Payloads.FLY_DOWN.setHandler(player -> {
            if(this.isEquipped(player)) {
                AttributeInstance gravity = player.getAttribute(Attributes.GRAVITY);
                assert gravity != null;
                gravity.setBaseValue(this.getNextGravity(player));
            }
        });
    }
    public void tick(ServerPlayer player){
        //player.sendOverlayMessage(Component.literal("gravity: " + this.getGravity(player)));
        //se estiver voando
        if(isFly(player)){
            AttributeInstance energy = getEnergy(player);
            if(energy.getValue() <= 0.0){
                this.toggleFly(player,false);
            }

            double decrem = energy.getValue() /100;

            //se jogador voando pra cima
            String d = "parado";
            if(this.flyingUp(player)){
                d="cima";
                decrem = decrem*1.5;
            }else if(this.flyingDown(player)){
                d="baixo";
                decrem = decrem*0.5;
            }
            //player.sendOverlayMessage(Component.literal("voando: " + d + " decrem: " + decrem));
            if(player.tickCount % 20 == 0) {
                //player.sendSystemMessage(Component.literal("d: " + (1 + (float) decrem)));
                player.getFoodData().addExhaustion((float) decrem);
                this.remEnergy(energy,decrem);
            }
            if(!this.canFly(player)){
                this.toggleFly(player,false);
            }
        }
    }
}

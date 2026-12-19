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

import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import nyxiaproject.nyxiaelementar.common.items.ElementalAttributes;

import java.util.List;

public class Abilities {
    public static final double ADD_SPEED = 0.04;
    //metodos getters
    public AttributeInstance getEnergy(Player player){
        return player.getAttribute(ElementalAttributes.ENERGY.attribute());
    }
    public AttributeInstance getMaxEnergy(Player player){
        return player.getAttribute(ElementalAttributes.MAX_ENERGY.attribute());
    }
    public double getPercentEnergy(Player player){
        return this.getEnergy(player).getValue() / this.getMaxEnergy(player).getValue();
    }
    //boolean
    public boolean isEquipped(Player player){
        return ItemsRegistries.getItemCurios(player,ElementalSlots.ELEMENTAL) != null;
    }
    public boolean canTickFlyUp(Player player){
        return player.tickCount % 2 == 0;
    }
    public boolean canTickFlyDown(Player player){
        return player.tickCount % 2 == 0;
    }
    public double getNextGravity(Player player){
        AttributeInstance attr_gravity = player.getAttribute(Attributes.GRAVITY);
        AttributeInstance attr_speed   = player.getAttribute(Attributes.MOVEMENT_SPEED);

        assert attr_gravity != null && attr_speed != null;

        double motion = player.getSpeed() / (attr_speed.getValue() * 1.5);
        double value = Math.min(0.02,Math.abs(this.getGravity(player)) + ADD_SPEED) * motion;

        return value;
    }
    public double getGravity(Player player){
        AttributeInstance gravity = player.getAttribute(Attributes.GRAVITY);
        return gravity != null ? gravity.getValue() : 0;
    }
    public boolean isFlyEnabled(Player player){
        AttributeInstance fly_mode     = player.getAttribute(ElementalAttributes.FLY_MODE.attribute());
        assert fly_mode != null;

        return fly_mode.getValue() >= 0;
    }
    public boolean canFly(Player player){
        ItemStack item = ItemsRegistries.getItemCurios(player,ElementalSlots.ELEMENTAL);
        return item != null && this.getAttribute(item,ElementalAttributes.LEVEL_MANA) > 0;
    }
    public boolean flyingUp(Player player){
        return this.isFly(player) && this.getGravity(player) < 0;
    }
    public boolean flyingDown(Player player){
        return this.isFly(player) && this.getGravity(player) > 0;
    }
    public boolean floatingFly(Player player){
        return this.isFly(player) && this.getGravity(player) == 0;
    }
    public boolean isFly(Player player){
        return isFlyEnabled(player) && !(player.onGround() || player.isInLiquid());
    }
    //int
    public int getAttribute(ItemStack itemStack, ElementalAttributes elementalAttributes){
        Integer value = itemStack.get(elementalAttributes.component());
        return value == null ? 0 : value;
    }
    //ItemStack
    public ItemStack getItemElemental(Player player){
        return ItemsRegistries.getItemCurios(player,ElementalSlots.ELEMENTAL);
    }

}

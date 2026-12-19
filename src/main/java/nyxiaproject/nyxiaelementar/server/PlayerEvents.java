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

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.level.gamerules.GameRules;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import nyxiaproject.nyxiaelementar.common.Global;
import nyxiaproject.nyxiaelementar.common.items.ElementalAttributes;

@EventBusSubscriber(modid = Global.MOD_ID)
public class PlayerEvents {
    @SubscribeEvent
    public static void onPlayerDeath(LivingDeathEvent event){
        if(event.getEntity() instanceof ServerPlayer player) {
            ServerElementar.ABILITIES.onPlayerDeath(player,event);
        }
    }
    @SubscribeEvent
    public static void onPlayerTickPost(PlayerTickEvent.Post event) {

        Player player = event.getEntity();

        // Roda apenas no servidor para evitar dessincronização
        if (player.level().isClientSide()) {
            return;
        }
        if(ServerElementar.ABILITIES.isEquipped(player)) {
            ServerElementar.ABILITIES.tick((ServerPlayer) player);
            ServerElementar.PARTICLES.tick((ServerPlayer) player);
        }

        AttributeInstance energy_attr = player.getAttribute(ElementalAttributes.ENERGY.attribute());
        AttributeInstance max_energy_attr = player.getAttribute(ElementalAttributes.MAX_ENERGY.attribute());

        double max_energy = max_energy_attr != null ? max_energy_attr.getValue() : 16.0;
        double energy = energy_attr != null ? energy_attr.getValue() : 0.0;
        double energyRatio = max_energy > 0.0 ? energy / max_energy : 0.0;

        MobEffectInstance regeneration = player.getEffect(MobEffects.REGENERATION);
        boolean needsHeal = !player.isDeadOrDying() && player.getHealth() < player.getMaxHealth();
        double healCost = 10.0;

        if (regeneration == null
                && needsHeal
                && energy_attr != null
                && energy >= healCost
                && energyRatio > 0.05
                && player.tickCount % 10 == 0) {
            player.heal(1.0F);
            energy_attr.setBaseValue(Math.max(0.0, energy_attr.getBaseValue() - healCost));
        }
        if (!canRegenFromFood(player)) {
            return;
        }

        FoodData foodData = player.getFoodData();
        int foodLevel = foodData.getFoodLevel();
        float saturation = foodData.getSaturationLevel();

        // Mesmo ritmo da regeneração natural de vida:
        // - Fome cheia (>= 20) com saturação > 0: a cada 10 ticks
        // - Fome >= 18: a cada 80 ticks

        boolean fastRegen = foodLevel >= 20 && saturation > 0.0F;
        int intervalHealth = 10;

        int intervalFood = fastRegen ? 10 : 80;
        int intervalAbsorption = 10;

        if (player.tickCount % intervalFood == 0) {
            double energyGain = fastRegen ? 2.0D : 1.0D;
            addEnergy(player, energyGain);
        }
        if(player.tickCount % intervalAbsorption == 0){
            if(player.getEffect(MobEffects.ABSORPTION) != null){
                addEnergy(player,max_energy * 0.01);
            }
        }

    }
    private static boolean canRegenFromFood(Player player) {
        if (player.isDeadOrDying() || player.isCreative() || player.isSpectator()) {
            return false;
        }

        // Respeita a game rule natural_regeneration do mundo
        ServerLevel level = (ServerLevel) player.level();

        if (!level.getGameRules().get(GameRules.NATURAL_HEALTH_REGENERATION)) {
            return false;
        }

        return player.getFoodData().getFoodLevel() >= 18;
    }

    private static void addEnergy(Player player, double amount) {

        AttributeInstance maxEnergyAttr = player.getAttribute(ElementalAttributes.MAX_ENERGY.attribute());
        AttributeInstance energyAttr = player.getAttribute(ElementalAttributes.ENERGY.attribute());

        if (maxEnergyAttr == null || energyAttr == null) {
            return;
        }

        double maxEnergy = maxEnergyAttr.getValue();
        double currentEnergy = energyAttr.getBaseValue();

        if (currentEnergy < maxEnergy) {
            energyAttr.setBaseValue(Math.min(maxEnergy, currentEnergy + amount));
        }
    }
}

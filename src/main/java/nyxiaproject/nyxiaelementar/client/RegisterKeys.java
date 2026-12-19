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

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import nyxiaproject.nyxiaelementar.common.Global;
import nyxiaproject.nyxiaelementar.common.items.ElementalAttributes;
import nyxiaproject.nyxiaelementar.common.networking.Payloads;

public class RegisterKeys {
    public static ClientAbilities abilities(){
        return ClientElementar.ABILITIES;
    }
    public static void registerKeys(){
        KeyMappings.FLY_MODE.onDown((player,keyMappings) -> {
            if(abilities().isEquipped(player)) {
                ClientPacketDistributor.sendToServer(Payloads.TOGGLE_FLIGHT_MODE.payload());
            }
        });
        KeyMappings.FLY_UP.onDownPress((player, keyMappings) -> {
            if(abilities().isEquipped(player)) {
                //player.sendSystemMessage(Component.literal("subindo"));
                AttributeInstance fly_mode = player.getAttribute(ElementalAttributes.FLY_MODE.attribute());
                if (fly_mode == null) return;

                boolean is_fly_mode = fly_mode.getValue() >= 0;
                if (is_fly_mode && !KeyMappings.FLY_DOWN.isDown()) {
                    ClientPacketDistributor.sendToServer(Payloads.FLY_UP.payload());
                }
            }
        });
        KeyMappings.FLY_UP.onUp((player,keyMappings) -> {
            if(ClientElementar.ABILITIES.isFlyEnabled(player) && !(KeyMappings.FLY_UP.isDown() && KeyMappings.FLY_DOWN.isDown())){
                ClientPacketDistributor.sendToServer(Payloads.FLY_FLOAT.payload());
            }
        });
        KeyMappings.FLY_DOWN.onUp((player,keyMappings) -> {
            if(ClientElementar.ABILITIES.isFlyEnabled(player) && !(KeyMappings.FLY_UP.isDown() && KeyMappings.FLY_DOWN.isDown())){
                ClientPacketDistributor.sendToServer(Payloads.FLY_FLOAT.payload());
            }
        });
        KeyMappings.FLY_DOWN.onDownPress((player,keyMappings) -> {
            if(abilities().isEquipped(player)) {
                if (ClientElementar.ABILITIES.isFlyEnabled(player) && !KeyMappings.FLY_UP.isDown()) {
                    ClientPacketDistributor.sendToServer(Payloads.FLY_DOWN.payload());
                }
            }
        });
    }
}

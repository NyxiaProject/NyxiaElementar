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

package nyxiaproject.nyxiaelementar.common.networking;

import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import nyxiaproject.nyxiaelementar.common.Global;

import java.util.function.Consumer;
import java.util.function.Supplier;

@EventBusSubscriber(modid = Global.MOD_ID)
public enum Payloads {
    TOGGLE_FLIGHT_MODE(ToggleFlightModePayload::new),
    FLY_UP(FlyUpPayload::new),
    FLY_FLOAT(FlyFloatPayload::new),
    FLY_DOWN(FlyDownPayload::new);

    public final Supplier<Payload<?>> PAYLOAD_SUPPLIER;
    private Consumer<ServerPlayer> handler = player -> {};
    Payloads(Supplier<Payload<?>> payloadSupplier){
        this.PAYLOAD_SUPPLIER = payloadSupplier;
    }
    //metodos setters
    public void setHandler(Consumer<ServerPlayer> handler){
        this.handler = handler;
    }
    //metodos getters
    public Payload<?> payload(){
        return this.PAYLOAD_SUPPLIER.get();
    }
    public Consumer<ServerPlayer> handler(){
        return this.handler;
    }
    @SubscribeEvent
    public static void onRegisterPayloads(RegisterPayloadHandlersEvent event){
        PayloadRegistrar registrar = event.registrar("1");
        for(Payloads payloadEnum:values()){
            payloadEnum.PAYLOAD_SUPPLIER.get().register(registrar,payloadEnum);
        }
    }
}

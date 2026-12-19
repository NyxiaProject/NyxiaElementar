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

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import nyxiaproject.nyxiaelementar.common.Global;
import org.jspecify.annotations.NonNull;

import java.util.function.Supplier;

public abstract class Payload<T extends Payload<T>> implements CustomPacketPayload {
    private final Type<T> type;
    private final StreamCodec<ByteBuf,T> streamCodec;
    public Payload(String path, Supplier<T> supplier){
        this.type = new Type<>(
                Identifier.fromNamespaceAndPath(Global.MOD_ID,path)
        );
        this.streamCodec = StreamCodec.of((buf,payload) -> {},byteBuf -> {
            return supplier.get();
        });
    }
    @Override
    public @NonNull Type<T> type() {
        return this.type;
    }
    public StreamCodec<ByteBuf,T> getStreamCodec(){
        return this.streamCodec;
    }
    public void register(PayloadRegistrar registrar,Payloads payloadEnum){
        registrar.playToServer(
            this.type(),
            this.getStreamCodec(),(payload,context) -> {
                context.enqueueWork(() -> {
                    if(context.player() instanceof ServerPlayer player){
                        payloadEnum.handler().accept(player);
                    }
                });
            }
        );
    }
}

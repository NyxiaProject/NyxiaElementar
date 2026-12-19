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

import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

public class ParticleEffects {
    public void tick(ServerPlayer player){
        ServerLevel level = player.level();
        this.spawnParticle(
                player.getBlockX(),player.getY(),player.getZ(),
                0.5,0.5,0.5,2,1,
                new DustParticleOptions(0x4444,1.0F),level
        );
    }

    private void spawnParticle(double x, double y, double z, double dx, double dy, double dz, int count, int speed, DustParticleOptions particleOptions,ServerLevel level){
        level.sendParticles(particleOptions,x,y,z,count,dx,dy,dz,speed);
    }
}

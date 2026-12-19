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

package nyxiaproject.nyxiaelementar.common.entities;

import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import nyxiaproject.nyxiaelementar.common.ElementalSlots;
import nyxiaproject.nyxiaelementar.common.ItemsRegistries;
import nyxiaproject.nyxiaelementar.common.items.ElementalAttributes;
import nyxiaproject.nyxiaelementar.server.ServerAbilities;
import nyxiaproject.nyxiaelementar.server.ServerElementar;
import org.jspecify.annotations.NonNull;

import java.util.Comparator;
import java.util.List;

public class AuraElementalEntity extends PathfinderMob {
    //private ManaItems drop;
    private StateEntity state = StateEntity.FALLING;

    private final double FALL_SPEED = -0.05D;
    private int timeDiscard = 60*8;

    public enum StateEntity{
        FALLING,JUMP,DROP;
        public static StateEntity get(String value){
            for(StateEntity stateEntity:values()){
                if(value.equals(stateEntity.name())){
                    return stateEntity;
                }
            }
            return FALLING;
        }
    }
    public AuraElementalEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        this.noPhysics = false;
        this.setNoGravity(true);
        this.setNoAi(true);

    }
    @Override
    public SoundEvent getAmbientSound(){
        return SoundEvents.AMETHYST_BLOCK_CHIME;
    }
    @Override
    public int getAmbientSoundInterval() {
        return 20*2;
    }

    @Override
    public void tick(){
        super.tick();
        if(level().isClientSide())return;

        DustParticleOptions particleOptions = new DustParticleOptions(0x00fff200,1);

        ServerLevel level = (ServerLevel) this.level();
        level.sendParticles(
                particleOptions,
                this.getX(),
                this.getY() + 0.2D,
                this.getZ(),
                8,
                0.18D,
                0.22D,
                0.18D,
                0.015D
        );
        if(this.state.equals(StateEntity.FALLING)) {
            this.setDeltaMovement(0, this.FALL_SPEED, 0);
            this.move(MoverType.SELF, this.getDeltaMovement());

            if (this.onGround() || this.verticalCollision) {
                this.setDeltaMovement(Vec3.ZERO);
                this.state = StateEntity.JUMP;
            }
        }else if(this.state.equals(StateEntity.JUMP)){
            this.setDeltaMovement(0, -this.FALL_SPEED, 0);
            this.move(MoverType.SELF, this.getDeltaMovement());
            AABB aabb = getBoundingBox().inflate(0.4D)
                    .expandTowards(0.0D, -0.04D, 0.0D)
                    .inflate(0.05D, 0.0D, 0.05D);

            Iterable<VoxelShape> iterable = level.getBlockCollisions(this,aabb);
            if(iterable.iterator().hasNext()){
                this.state = StateEntity.DROP;
                this.setDeltaMovement(Vec3.ZERO);
            }

        }else if(this.state.equals(StateEntity.DROP)){
            AABB touchBox = this.getBoundingBox().inflate(0.3D);

            List<Player> touchingPlayers = level.getEntitiesOfClass(
                    Player.class,
                    touchBox,
                    player -> player.isAlive() && this.playerIsSurvival(player)
            );

            Player closestPlayer = touchingPlayers.stream()
                    .min(Comparator.comparingDouble(player -> player.distanceToSqr(this)))
                    .orElse(null);
            if(closestPlayer != null){
                this.pickupMana(closestPlayer);
            }
            if(this.tickCount % 20 == 0) {
                this.timeDiscard--;
            }
        }
        if(this.timeDiscard <= 0){
            this.discard();
        }
    }
    private void pickupMana(Player player){
        ServerLevel serverLevel = (ServerLevel) player.level();
        ItemStack stack = ItemsRegistries.getItemCurios(player, ElementalSlots.ELEMENTAL);
        if(stack != null) {
            int level = ServerElementar.ABILITIES.getAttribute(stack,ElementalAttributes.LEVEL_MANA);

            stack.set(ElementalAttributes.LEVEL_MANA.component(),level+1);
            serverLevel.playLocalSound(player,SoundEvents.AMETHYST_BLOCK_RESONATE, SoundSource.AMBIENT,5,1);
            this.discard();
        }
    }
    private boolean playerIsSurvival(Player player){
        GameType gameType = player.gameMode();
        if(gameType != null){
            return gameType.isSurvival();
        }
        return false;
    }
    @Override
    protected void defineSynchedData(SynchedEntityData.@NonNull Builder builder) {
        super.defineSynchedData(builder);
    }
    @Override
    public boolean hurtServer(@NonNull ServerLevel serverLevel, @NonNull DamageSource damageSource, float v) {
        return false;
    }
    @Override
    protected void readAdditionalSaveData(@NonNull ValueInput valueInput) {
        this.state = StateEntity.get(valueInput.getStringOr("state","FALLING"));
        this.tickCount = valueInput.getIntOr("timeDiscard",60*8);
    }
    @Override
    protected void addAdditionalSaveData(@NonNull ValueOutput valueOutput) {
        valueOutput.putString("state",this.state.name());
        valueOutput.putInt("timeDiscard",this.timeDiscard);
    }
}

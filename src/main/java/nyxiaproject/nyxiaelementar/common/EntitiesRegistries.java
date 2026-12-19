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
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import nyxiaproject.nyxiaelementar.common.entities.AuraElementalEntity;

import java.util.function.Supplier;

@EventBusSubscriber(modid = Global.MOD_ID)
public enum EntitiesRegistries {
    AURA_ELEMENTAL(AuraElementalEntity::new,() ->
            PathfinderMob.createMobAttributes()
                    .add(Attributes.MAX_HEALTH, 20.0D)
                    .add(Attributes.MOVEMENT_SPEED, 0.25D)
                    .build()

    );

    public final Supplier<AttributeSupplier> ATTRIBUTE_SUPPLIER;

    private final EntityType.EntityFactory<AuraElementalEntity> FACTORY;
    private DeferredHolder<EntityType<?>, EntityType<AuraElementalEntity>> registry;

    EntitiesRegistries(EntityType.EntityFactory<AuraElementalEntity> factory,Supplier<AttributeSupplier> attributeSupplier) {
        this.FACTORY = factory;
        this.ATTRIBUTE_SUPPLIER = attributeSupplier;
    }
    public DeferredHolder<EntityType<?>, EntityType<AuraElementalEntity>> registry(){
        return this.registry;
    }
    public static final DeferredRegister<EntityType<?>> REGISTER =
            DeferredRegister.create(Registries.ENTITY_TYPE, Global.MOD_ID);

    public void build() {
        String name = name().toLowerCase();
        ResourceKey<EntityType<?>> resourceKey = ResourceKey.create(
                Registries.ENTITY_TYPE,
                Identifier.fromNamespaceAndPath(Global.MOD_ID, name)
        );
        this.registry = REGISTER.register(name, () -> EntityType.Builder
                .of(this.FACTORY, MobCategory.MISC)
                .sized(0.4F, 0.4F)
                .clientTrackingRange(8)
                .updateInterval(1)
                .build(resourceKey));
    }

    public static void register(IEventBus modBus) {
        for (EntitiesRegistries entity : values()) {
            entity.build();
        }
        REGISTER.register(modBus);
    }

    @SubscribeEvent
    public static void onRegisterAttributes(EntityAttributeCreationEvent event) {
        for (EntitiesRegistries entity : values()) {
            event.put(
                    entity.registry.get(),
                    entity.ATTRIBUTE_SUPPLIER.get()
            );
        }
    }
}
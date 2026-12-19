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

package nyxiaproject.nyxiaelementar.server.datagen;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.DisplayInfo;
import net.minecraft.advancements.triggers.RecipeCraftedTrigger;
import net.minecraft.core.ClientAsset;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Recipe;
import nyxiaproject.nyxiaelementar.common.Global;
import nyxiaproject.nyxiaelementar.common.ItemsRegistries;

import java.util.Optional;

public class ElementalAdvancements {
    public static final ResourceKey<Advancement> CRAFT_ELEMENTAL_STONE = ResourceKey.create(
            Registries.ADVANCEMENT,
            Identifier.fromNamespaceAndPath(Global.MOD_ID,"nyxia_smp/craft_elemental_stone")
    );
    public static void bootstrap(BootstrapContext<Advancement> context){

        DisplayInfo displayInfo = new DisplayInfo(
                new ItemStackTemplate(ItemsRegistries.ELEMENTAL_STONE.registry.asItem()),
                Component.translatable("advancement." + Global.MOD_ID + ".craft_elemental_stone.title"),
                Component.translatable("advancement." + Global.MOD_ID + ".craft_elemental_stone.description"),
                Optional.of(new ClientAsset.ResourceTexture(Identifier.fromNamespaceAndPath("minecraft", "gui/advancements/backgrounds/stone"))),
                AdvancementType.TASK,
                true,
                true,
                false
        );
        ResourceKey<Recipe<?>> elementalStoneRecipe = ResourceKey.create(
                Registries.RECIPE,
                Identifier.fromNamespaceAndPath(Global.MOD_ID, "elemental_stone")
        );
        HolderGetter<Recipe<?>> recipes = context.lookup(Registries.RECIPE);
        Holder<Recipe<?>> recipeHolder = recipes.getOrThrow(elementalStoneRecipe);
        HolderSet<Recipe<?>> holderSet = HolderSet.direct(recipeHolder);

        AdvancementHolder advancement = Advancement.Builder.advancement()
                .display(displayInfo)
                .addCriterion(
                        "crafted_elemental_stone",
                        RecipeCraftedTrigger.TriggerInstance.craftedItem(
                                holderSet
                        )
                )
                .build(CRAFT_ELEMENTAL_STONE.identifier());
        context.register(CRAFT_ELEMENTAL_STONE,advancement.value());
    }
}

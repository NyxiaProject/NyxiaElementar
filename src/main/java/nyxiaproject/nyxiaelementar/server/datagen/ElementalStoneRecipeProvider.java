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
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;

import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import net.minecraft.world.item.crafting.Recipe;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import nyxiaproject.nyxiaelementar.common.Global;
import nyxiaproject.nyxiaelementar.common.ItemsRegistries;

@EventBusSubscriber(modid = Global.MOD_ID,value = Dist.DEDICATED_SERVER)
public class ElementalStoneRecipeProvider extends RecipeProvider {
    public ElementalStoneRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);
    }

    @Override
    protected void buildRecipes() {
        this.shaped(RecipeCategory.MISC,ItemsRegistries.ELEMENTAL_STONE.registry)
                .pattern("GAG")
                .pattern("ADA")
                .pattern("GAG")
                .define('D', Items.DIAMOND)
                .define('A',Items.AMETHYST_SHARD)
                .define('G',Items.GOLD_INGOT)
                .unlockedBy("has_diamond",this.has(Items.DIAMOND))
                .unlockedBy("has_amethyst_shard",this.has(Items.AMETHYST_SHARD))
                .save(this.output);
    }

    @SubscribeEvent
    public static void gatherDataRegistry(GatherDataRegistryEntriesEvent event){
        event.recipe(ElementalStoneRecipeProvider::new);
        event.add(Registries.ADVANCEMENT,ElementalAdvancements::bootstrap);
    }
}

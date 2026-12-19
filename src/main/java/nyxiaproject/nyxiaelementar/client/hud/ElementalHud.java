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

package nyxiaproject.nyxiaelementar.client.hud;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Util;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import nyxiaproject.nyxiaelementar.common.Global;
import nyxiaproject.nyxiaelementar.common.items.ElementalAttributes;

public class ElementalHud {
    private static final Identifier ARMOR_EMPTY_SPRITE = Identifier.withDefaultNamespace("hud/armor_empty");
    private static final Identifier ARMOR_HALF_SPRITE = Identifier.withDefaultNamespace("hud/armor_half");
    private static final Identifier ARMOR_FULL_SPRITE = Identifier.withDefaultNamespace("hud/armor_full");
    private static final Identifier FOOD_EMPTY_SPRITE = Identifier.withDefaultNamespace("hud/food_empty");
    private static final Identifier FOOD_HALF_SPRITE = Identifier.withDefaultNamespace("hud/food_half");
    private static final Identifier FOOD_FULL_SPRITE = Identifier.withDefaultNamespace("hud/food_full");

    private static final Identifier FOOD_EMPTY_HUNGER_SPRITE = Identifier.withDefaultNamespace("hud/food_empty_hunger");
    private static final Identifier FOOD_HALF_HUNGER_SPRITE  = Identifier.withDefaultNamespace("hud/food_half_hunger");
    private static final Identifier FOOD_FULL_HUNGER_SPRITE  = Identifier.withDefaultNamespace("hud/food_full_hunger");

    private static final Identifier ENERGY_MANA_ICON         = Identifier.fromNamespaceAndPath(Global.MOD_ID,"hud/energy_bar/energy_icon");

    private static final Identifier ENERGY_MANA_FULL_SPRITE  = Identifier.withDefaultNamespace("hud/experience_bar_progress");

    private static final Identifier ENERGY_MANA_BAR_BACKGROUND = Identifier.fromNamespaceAndPath(Global.MOD_ID,"hud/energy_bar/energy_bar_background");
    private static final Identifier ENERGY_MANA_BAR_FULL       = Identifier.fromNamespaceAndPath(Global.MOD_ID,"hud/energy_bar/energy_bar_full");

    private static final Identifier MANA_SLOT = Identifier.withDefaultNamespace("hud/effect_background_ambient");

    public static final int HEARTS_PER_ROW = 23;
    public static final int HEART_SIZE = 9;
    public static final int HEART_SEPARATION = 8; // Ajuste se quiser mais colado ou mais espaçado

    public static final int ARMOR_ICONS = 10;
    public static final int ARMOR_SIZE = 9;
    public static final int ARMOR_SEPARATION = 8;

    public static final int FOOD_ICONS = 10;
    public static final int FOOD_SIZE = 9;
    public static final int FOOD_SEPARATION = 8;

    public static final int[] ENERGY_MANA_ICON_SIZE = {11,16};
    public static final int ENERGY_MANA_SEPARATION = 4;

    public static final int[] ENERGY_MANA_BAR_BACKGROUND_SIZE = {182,5};

    public static final int[] MANA_HOTBAR_GRIDSIZE = {3,3};
    public static final int MANA_SLOT_SIZE = 24;
    public static final int MANA_HOTBAR_SEPARATION = 8;

    private static final RandomSource RANDOM = RandomSource.create();

    private static int lastHealth = 0;
    private static int displayHealth = 0;
    private static long lastHealthTime = 0L;
    private static long healthBlinkTime = 0L;
    public static int getLeftEnergyBase(GuiGraphicsExtractor graphics){
        return (graphics.guiWidth() / 2 - 91);
    }
    public static int getLeftEnergyIcon(GuiGraphicsExtractor graphics){
        return (getLeftEnergyBase(graphics) + ((HEARTS_PER_ROW * (HEART_SIZE-1)) / 2) - (ENERGY_MANA_ICON_SIZE[0]/2)) ;
    }
    public static int getTotalHeartRows(LocalPlayer player) {
        int currentHealth = Mth.ceil(player.getHealth());
        float maxHealth = Math.max((float) player.getAttributeValue(Attributes.MAX_HEALTH), (float) currentHealth);
        int absorption = Mth.ceil(player.getAbsorptionAmount());
        return Math.max(1, Mth.ceil(((maxHealth) + (float) absorption) / 2.0F / (float) HEARTS_PER_ROW));
    }

    public static int getYEnergyBase(GuiGraphicsExtractor graphics){
        return (graphics.guiHeight() - 39) - (HEART_SIZE + ENERGY_MANA_ICON_SIZE[1] + ENERGY_MANA_SEPARATION);
    }

    public static int getHeartRowHeight(int totalRows) {
        return Math.max(10 - (totalRows - 2), 3);
    }
    private static boolean hasVehicleWithHealth(LocalPlayer player) {
        Entity vehicle = player.getVehicle();
        if (vehicle instanceof LivingEntity living && living.showVehicleHealth()) {
            float maxVehicleHealth = living.getMaxHealth();
            int hearts = (int) (maxVehicleHealth + 0.5F) / 2;
            return Math.min(hearts, 30) > 0;
        }
        return false;
    }

    public static void renderSlot(GuiGraphicsExtractor graphics,int x,int y){
        graphics.blitSprite(RenderPipelines.GUI_TEXTURED,MANA_SLOT,x,y,MANA_SLOT_SIZE,MANA_SLOT_SIZE);
    }

    public static void extractManaHotbar(GuiGraphicsExtractor graphics,LocalPlayer player){
        if(true)return;

        Minecraft mc = Minecraft.getInstance();
        if(isHiddenHud(mc,player)){
            return;
        }
        int xBase = getLeftEnergyBase(graphics) + ENERGY_MANA_BAR_BACKGROUND_SIZE[0];
        xBase+= MANA_HOTBAR_SEPARATION;
        int yBase = getYEnergyBase(graphics) - 8;

        for(int x = 0;x < MANA_HOTBAR_GRIDSIZE[0];x++){
            for(int y = 0;y < MANA_HOTBAR_GRIDSIZE[1];y++){
                renderSlot(graphics,xBase + (x*MANA_SLOT_SIZE),yBase + (y*MANA_SLOT_SIZE));
            }
        }
    }
    public static void extractEnergyManaLevel(GuiGraphicsExtractor graphics,LocalPlayer player){
        Minecraft mc = Minecraft.getInstance();
        if(isHiddenHud(mc,player)){
            return;
        }
        double attr_energy = player.getAttributeValue(ElementalAttributes.ENERGY.attribute());
        double attr_max_energy = player.getAttributeValue(ElementalAttributes.MAX_ENERGY.attribute());

        //se o valor for zero
        if(attr_energy == 0 && attr_max_energy == 0){
            return;
        }
        int yBase = getYEnergyBase(graphics)+(ENERGY_MANA_ICON_SIZE[1]/2);

        double max_energy = attr_max_energy;
        double energy = Math.min(attr_energy, max_energy);

        double progress = energy / max_energy;

        //System.out.println(getTotalHeartRows(player));
        int extraHearts = Math.max(getTotalHeartRows(player)-1,0) * HEART_SIZE;
        //BARRA
        int width = (int)(ENERGY_MANA_BAR_BACKGROUND_SIZE[0] * progress);

        graphics.blitSprite(
                RenderPipelines.GUI_TEXTURED,ENERGY_MANA_BAR_FULL,
                ENERGY_MANA_BAR_BACKGROUND_SIZE[0],
                ENERGY_MANA_BAR_BACKGROUND_SIZE[1],
                0,0,getLeftEnergyBase(graphics),yBase-extraHearts,
                width,ENERGY_MANA_BAR_BACKGROUND_SIZE[1]
        );
        graphics.blitSprite(
                RenderPipelines.GUI_TEXTURED,ENERGY_MANA_BAR_BACKGROUND,
                getLeftEnergyBase(graphics),yBase-extraHearts,ENERGY_MANA_BAR_BACKGROUND_SIZE[0],ENERGY_MANA_BAR_BACKGROUND_SIZE[1]
        );

        //icon
        graphics.blitSprite(
                RenderPipelines.GUI_TEXTURED,ENERGY_MANA_ICON,
                getLeftEnergyIcon(graphics),getYEnergyBase(graphics)-extraHearts,11,16
        );
    }
    public static void extractFoodLevel(GuiGraphicsExtractor graphics,LocalPlayer player){
        Minecraft mc = Minecraft.getInstance();
        if(isHiddenHud(mc,player)){
            return;
        }

        // se estiver em montaria com vida visível, não desenha a fome
        if (hasVehicleWithHealth(player)) {
            return;
        }

        int tickCount = mc.gui.hud.getGuiTicks();
        RANDOM.setSeed((long) tickCount * 312871L);

        int xRight = graphics.guiWidth() / 2 + 91;
        int yLineBase = graphics.guiHeight() - 39;

        FoodData foodData = player.getFoodData();
        int food = foodData.getFoodLevel();

        Identifier empty;
        Identifier half;
        Identifier full;

        if (player.hasEffect(MobEffects.HUNGER)) {
            empty = FOOD_EMPTY_HUNGER_SPRITE;
            half = FOOD_HALF_HUNGER_SPRITE;
            full = FOOD_FULL_HUNGER_SPRITE;
        } else {
            empty = FOOD_EMPTY_SPRITE;
            half = FOOD_HALF_SPRITE;
            full = FOOD_FULL_SPRITE;
        }

        for (int i = 0; i < FOOD_ICONS; ++i) {
            int yo = yLineBase;

            if (foodData.getSaturationLevel() <= 0.0F && tickCount % (Math.max(1, food) * 3 + 1) == 0) {
                yo = yLineBase + (RANDOM.nextInt(3) - 1);
            }

            int xo = xRight - i * FOOD_SEPARATION - FOOD_SIZE;
            graphics.blitSprite(RenderPipelines.GUI_TEXTURED, empty, xo, yo, FOOD_SIZE, FOOD_SIZE);

            if (i * 2 + 1 < food) {
                graphics.blitSprite(RenderPipelines.GUI_TEXTURED, full, xo, yo, FOOD_SIZE, FOOD_SIZE);
            } else if (i * 2 + 1 == food) {
                graphics.blitSprite(RenderPipelines.GUI_TEXTURED, half, xo, yo, FOOD_SIZE, FOOD_SIZE);
            }
        }
    }
    public static void extractArmorLevel(GuiGraphicsExtractor graphics,LocalPlayer player) {
        Minecraft mc = Minecraft.getInstance();
        if(isHiddenHud(mc,player)){
            return;
        }

        int armor = player.getArmorValue();
        if (armor <= 0) {
            return;
        }

        int xLeft = graphics.guiWidth() / 2 - 91;
        int yArmor = graphics.guiHeight() - 39;

        for (int i = 0; i < ARMOR_ICONS; ++i) {
            int xo = xLeft + i * ARMOR_SEPARATION;
            if (i * 2 + 1 < armor) {
                graphics.blitSprite(RenderPipelines.GUI_TEXTURED, ARMOR_FULL_SPRITE, xo, yArmor, ARMOR_SIZE, ARMOR_SIZE);
            } else if (i * 2 + 1 == armor) {
                graphics.blitSprite(RenderPipelines.GUI_TEXTURED, ARMOR_HALF_SPRITE, xo, yArmor, ARMOR_SIZE, ARMOR_SIZE);
            } else {
                graphics.blitSprite(RenderPipelines.GUI_TEXTURED, ARMOR_EMPTY_SPRITE, xo, yArmor, ARMOR_SIZE, ARMOR_SIZE);
            }
        }
    }
    public static void extractHealthLevel(GuiGraphicsExtractor graphics, LocalPlayer player) {
        Minecraft mc = Minecraft.getInstance();
        if(isHiddenHud(mc,player)){
            return;
        }
        int tickCount = mc.gui.hud.getGuiTicks();

        int currentHealth = Mth.ceil(player.getHealth());
        boolean blink = healthBlinkTime > (long) tickCount && (healthBlinkTime - (long) tickCount) / 3L % 2L == 1L;
        long timeMillis = Util.getMillis();

        if (currentHealth < lastHealth && player.damageCooldownTime > 0) {
            lastHealthTime = timeMillis;
            healthBlinkTime = (long) (tickCount + 20);
        } else if (currentHealth > lastHealth && player.damageCooldownTime > 0) {
            lastHealthTime = timeMillis;
            healthBlinkTime = (long) (tickCount + 10);
        }

        if (timeMillis - lastHealthTime > 1000L) {
            displayHealth = currentHealth;
            lastHealthTime = timeMillis;
        }

        lastHealth = currentHealth;
        int oldHealth = displayHealth;

        RANDOM.setSeed((long) tickCount * 312871L);

        // Posição base: ajuste xLeft se quiser centralizar a fileira de 23 corações
        // Ex.: largura visual de 23 corações com separação 8px é ~23 * 8 + 1 = 185px
        int xLeft = graphics.guiWidth() / 2 - 91;
        int yLineBase = graphics.guiHeight() - 49;

        float maxHealth = Math.max((float) player.getAttributeValue(Attributes.MAX_HEALTH), (float) Math.max(oldHealth, currentHealth));
        int totalAbsorption = Mth.ceil(player.getAbsorptionAmount());

        // Agora divide por 23.0F (em vez de 10.0F) para quebrar linha só após 23 corações
        int numHealthRows = Mth.ceil((maxHealth + (float) totalAbsorption) / 2.0F / (float) HEARTS_PER_ROW);
        int healthRowHeight = Math.max(10 - (numHealthRows - 2), 3);

        int heartOffsetIndex = -1;
        if (player.hasEffect(MobEffects.REGENERATION)) {
            heartOffsetIndex = tickCount % Mth.ceil(maxHealth + 5.0F);
        }

        extractHearts(
                graphics,
                player,
                xLeft,
                yLineBase,
                healthRowHeight,
                heartOffsetIndex,
                maxHealth,
                currentHealth,
                oldHealth,
                totalAbsorption,
                blink
        );
    }

    private static void extractHearts(
            GuiGraphicsExtractor graphics,
            Player player,
            int xLeft,
            int yLineBase,
            int healthRowHeight,
            int heartOffsetIndex,
            float maxHealth,
            int currentHealth,
            int oldHealth,
            int absorption,
            boolean blink
    ) {
        Hud.HeartType type = resolveHeartType(player);
        boolean isHardcore = player.level().getLevelData().isHardcore();

        int healthContainerCount = Mth.ceil(maxHealth / 2.0F);
        int absorptionContainerCount = Mth.ceil(absorption / 2.0F);
        int maxHealthHalvesCount = healthContainerCount * 2;

        for (int containerIndex = healthContainerCount + absorptionContainerCount - 1; containerIndex >= 0; --containerIndex) {
            // Quebra em nova linha a cada 23 corações e sobe yLineBase - row * healthRowHeight
            int row = containerIndex / HEARTS_PER_ROW;
            int column = containerIndex % HEARTS_PER_ROW;

            int xo = xLeft + column * HEART_SEPARATION;
            int yo = yLineBase - row * healthRowHeight;

            if (currentHealth + absorption <= 4) {
                yo += RANDOM.nextInt(2);
            }

            if (containerIndex < healthContainerCount && containerIndex == heartOffsetIndex) {
                yo -= 2;
            }

            // Fundo/contorno do coração
            graphics.blitSprite(
                    RenderPipelines.GUI_TEXTURED,
                    Hud.HeartType.CONTAINER.getSprite(isHardcore, false, false),
                    xo, yo, HEART_SIZE, HEART_SIZE
            );

            int halves = containerIndex * 2;
            boolean isAbsorptionHeart = containerIndex >= healthContainerCount;

            if (isAbsorptionHeart) {
                int absorptionHalves = halves - maxHealthHalvesCount;
                if (absorptionHalves < absorption) {
                    boolean halfHeart = absorptionHalves + 1 == absorption;
                    Hud.HeartType absType = type == Hud.HeartType.WITHERED ? type : Hud.HeartType.ABSORBING;
                    graphics.blitSprite(
                            RenderPipelines.GUI_TEXTURED,
                            absType.getSprite(isHardcore, halfHeart, false),
                            xo, yo, HEART_SIZE, HEART_SIZE
                    );
                }
            }

            if (blink && halves < oldHealth) {
                boolean halfHeart = halves + 1 == oldHealth;
                graphics.blitSprite(
                        RenderPipelines.GUI_TEXTURED,
                        type.getSprite(isHardcore, halfHeart, true),
                        xo, yo, HEART_SIZE, HEART_SIZE
                );
            }

            if (halves < currentHealth) {
                boolean halfHeart = halves + 1 == currentHealth;
                graphics.blitSprite(
                        RenderPipelines.GUI_TEXTURED,
                        type.getSprite(isHardcore, halfHeart, false),
                        xo, yo, HEART_SIZE, HEART_SIZE
                );
            }
        }
    }

    private static Hud.HeartType resolveHeartType(Player player) {
        if (player.hasEffect(MobEffects.POISON)) {
            return Hud.HeartType.POISIONED;
        } else if (player.hasEffect(MobEffects.WITHER)) {
            return Hud.HeartType.WITHERED;
        } else if (player.isFullyFrozen()) {
            return Hud.HeartType.FROZEN;
        }
        return Hud.HeartType.NORMAL;
    }
    private static boolean isHiddenHud(Minecraft mc,LocalPlayer player){
        if (mc.gui.hud.isHidden() || mc.gameMode == null || !mc.gameMode.canHurtPlayer()) {
            return true;
        }else return player.isCreative() || player.isSpectator();
    }
}
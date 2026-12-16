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

package nyxiaproject.nyxiaelementar.client.model;

import com.geckolib.animatable.GeoAnimatable;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.animation.object.PlayState;
import com.geckolib.animation.state.AnimationTest;
import com.geckolib.util.GeckoLibUtil;
import nyxiaproject.nyxiaelementar.client.WingDataTickets;
import org.jspecify.annotations.NonNull;

public class WingGeoAnimatable implements GeoAnimatable {

    public enum Animations{
        IDLE(PlayState.CONTINUE),
        FLY(PlayState.CONTINUE),
        FLY_START(PlayState.STOP),
        WALK(PlayState.STOP),
        WALK_STOP(PlayState.STOP);

        public final String NAME;
        public final PlayState PLAYSTATE;
        public RawAnimation RAW_ANIMATION;
        Animations(PlayState playState){
            this.NAME = this.name().toLowerCase();
            this.PLAYSTATE = playState;
        }
        public void setAnimation(AnimationTest<WingGeoAnimatable> test){
            test.controller().setAnimation(this.RAW_ANIMATION);
        }
        public void register(){
            RawAnimation rawAnimation = RawAnimation.begin();
            if(this.PLAYSTATE.equals(PlayState.CONTINUE)){
                this.RAW_ANIMATION = rawAnimation.thenLoop(this.NAME);
            }else {
                this.RAW_ANIMATION = rawAnimation.thenPlay(this.NAME);
            }
        }
        public static void registers(){
            for(Animations animations:Animations.values()){
                animations.register();
            }
        }
    }
    public WingGeoAnimatable(){
        Animations.registers();
    }
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllerRegistrar) {

        controllerRegistrar.add(new AnimationController<WingGeoAnimatable>("wing_controler", 5, test -> {
            int tick = test.controller().getTransitionTicks();
            //verificando se esta se movendo
            //boolean is_moving = Boolean.TRUE.equals(test.renderState().getGeckolibData(DataTickets.IS_MOVING));

            if(WingDataTickets.IS_MOVING.test(test)){
                return test.setAndContinue(Animations.WALK.RAW_ANIMATION);
            }else if(WingDataTickets.IS_IDLE.test(test)){//nao esta se movendo

                //se a ultima animaçao terminou:
                if(test.controller().hasAnimationFinished()){
                    //se a ultima animacao foi de andar
                    if(test.isCurrentAnimation(Animations.WALK.RAW_ANIMATION)) {
                        //entao deve iniciar parada
                        return test.setAndContinue(Animations.WALK_STOP.RAW_ANIMATION);
                    }else {//terminou a animaçao de parada
                        return test.setAndContinue(Animations.IDLE.RAW_ANIMATION);
                    }
                }
            }
            return PlayState.CONTINUE;
        }));
    }

    @Override
    public @NonNull AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }
}

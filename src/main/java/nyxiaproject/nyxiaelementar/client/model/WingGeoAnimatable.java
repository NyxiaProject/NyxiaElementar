package nyxiaproject.nyxiaelementar.client.model;

import com.geckolib.animatable.GeoAnimatable;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.animation.object.PlayState;
import com.geckolib.util.GeckoLibUtil;
import nyxiaproject.nyxiaelementar.client.WingDataTickets;
import org.jspecify.annotations.NonNull;

public class WingGeoAnimatable implements GeoAnimatable {

    public enum Animations {
        IDLE(RawAnimation.begin().thenLoop("idle")),
        FLY(RawAnimation.begin().thenLoop("fly")),
        FLY_START(RawAnimation.begin().thenPlay("fly_start")),
        WALK(RawAnimation.begin().thenPlay("walk")),
        WALK_STOP(RawAnimation.begin().thenPlay("walk_stop"));

        public final RawAnimation rawAnimation;

        Animations(RawAnimation rawAnimation) {
            this.rawAnimation = rawAnimation;
        }
    }

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private boolean wasWalking = false;
    private boolean playingWalkStop = false;

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllerRegistrar) {
        controllerRegistrar.add(new AnimationController<WingGeoAnimatable>("wing_controller", 5, test -> {
            // 1. Voo tem prioridade quando estiver voando
            if (WingDataTickets.IS_FLY.test(test)) {
                wasWalking = false;
                playingWalkStop = false;
                return test.setAndContinue(Animations.FLY.rawAnimation);
            }
            // 2. Andando no chão
            if (WingDataTickets.IS_MOVING.test(test)) {
                wasWalking = true;
                //playingWalkStop = false;
                return test.setAndContinue(Animations.WALK.rawAnimation);
            }

            return test.setAndContinue(Animations.IDLE.rawAnimation);
        }));
    }

    @Override
    public @NonNull AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }
}
package net.lemon.animalia.entity.bases.helpers;

import net.lemon.animalia.entity.bases.AnimaliaLandBase;
import org.jetbrains.annotations.Nullable;

public interface IFeedBaby {
    int FEED_PHASE_NONE = 0;
    int FEED_PHASE_CARRY = 1;
    int FEED_PHASE_FEEDING = 2;

    int getFeedPhase();

    void setFeedPhase(int phase);

    float getFeedNutrition();

    void setFeedNutrition(float nutrition);

    @Nullable
    AnimaliaLandBase getFeedPartner();

    void setFeedPartner(@Nullable AnimaliaLandBase partner);

    default int getFeedLength() {
        return 60;
    }

    default boolean isFeeding() {
        return this.getFeedPhase() != FEED_PHASE_NONE;
    }
}
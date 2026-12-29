package net.lemon.animalia.entity.bases.helpers;

public interface ISizeMult {

    float getVarSizeMultiplier();

    default float babyMult() {
        return 0.3f;
    }
}
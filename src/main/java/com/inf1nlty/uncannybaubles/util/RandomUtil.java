package com.inf1nlty.uncannybaubles.util;

import java.util.Random;

public final class RandomUtil {

    private static final Random RANDOM = new Random();

    public static boolean rollChance(double probability) {
        if (!Double.isFinite(probability) || probability <= 0.0D) return false;
        if (probability >= 1.0D) return true;

        return RANDOM.nextDouble() < probability;
    }
}

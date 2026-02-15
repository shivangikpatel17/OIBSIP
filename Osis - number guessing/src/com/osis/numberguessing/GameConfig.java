package com.osis.numberguessing;

public final class GameConfig {
    public final int minNumber;
    public final int maxNumber;
    public final int maxAttemptsPerRound;
    public final int totalRounds;

    public GameConfig(int minNumber, int maxNumber, int maxAttemptsPerRound, int totalRounds) {
        if (minNumber >= maxNumber) throw new IllegalArgumentException("minNumber must be < maxNumber");
        if (maxAttemptsPerRound <= 0) throw new IllegalArgumentException("maxAttemptsPerRound must be > 0");
        if (totalRounds <= 0) throw new IllegalArgumentException("totalRounds must be > 0");
        this.minNumber = minNumber;
        this.maxNumber = maxNumber;
        this.maxAttemptsPerRound = maxAttemptsPerRound;
        this.totalRounds = totalRounds;
    }

    public static GameConfig defaults() {
        return new GameConfig(1, 100, 7, 3);
    }
}

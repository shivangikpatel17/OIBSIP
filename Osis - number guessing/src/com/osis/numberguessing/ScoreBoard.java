package com.osis.numberguessing;

public final class ScoreBoard {
    private int totalScore = 0;
    private int roundsWon = 0;

    public void addWin(int points) {
        roundsWon++;
        totalScore += Math.max(points, 0);
    }

    public void addLoss() {
        // no-op for now (could subtract points if desired)
    }

    public int getTotalScore() {
        return totalScore;
    }

    public int getRoundsWon() {
        return roundsWon;
    }
}

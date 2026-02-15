package com.osis.numberguessing;

import java.util.Random;

public final class NumberGuessingGame {
    private final GameConfig config;
    private final GameIO io;
    private final Random random;
    private final ScoreBoard scoreBoard;

    public NumberGuessingGame(GameConfig config) {
        this.config = config;
        this.io = new GameIO();
        this.random = new Random();
        this.scoreBoard = new ScoreBoard();
    }

    public void start() {
        io.info(
                "Welcome to Guess the Number!\n\n" +
                "Rules:\n" +
                "- The computer picks a number between " + config.minNumber + " and " + config.maxNumber + ".\n" +
                "- You get " + config.maxAttemptsPerRound + " attempts each round.\n" +
                "- There are " + config.totalRounds + " rounds.\n" +
                "- More points if you guess in fewer attempts.\n"
        );

        for (int round = 1; round <= config.totalRounds; round++) {
            boolean won = playRound(round);
            if (!won) {
                // keep playing next rounds anyway (as requested: "adding more rounds")
            }

            if (round < config.totalRounds) {
                boolean continueNext = io.promptYesNo(
                        "Round " + round + " finished.\n" +
                        "Current score: " + scoreBoard.getTotalScore() + "\n\n" +
                        "Start next round?"
                );
                if (!continueNext) break;
            }
        }

        io.info(
                "Game over!\n\n" +
                "Rounds won: " + scoreBoard.getRoundsWon() + "\n" +
                "Total score: " + scoreBoard.getTotalScore() + "\n"
        );
    }

    private boolean playRound(int roundNumber) {
        int secret = nextSecretNumber();
        int attemptsLeft = config.maxAttemptsPerRound;

        io.info("Round " + roundNumber + " begins!\nGuess a number between " + config.minNumber + " and " + config.maxNumber + ".");

        int attemptsUsed = 0;
        while (attemptsLeft > 0) {
            Integer guess = io.promptInt("Attempt " + (attemptsUsed + 1) + "/" + config.maxAttemptsPerRound + ": Enter your guess:");
            if (guess == null) {
                io.info("You cancelled. Ending the game.");
                System.exit(0);
            }

            if (guess < config.minNumber || guess > config.maxNumber) {
                io.info("Out of range. Please enter a number between " + config.minNumber + " and " + config.maxNumber + ".");
                continue; // don't count out-of-range as an attempt
            }

            attemptsUsed++;
            attemptsLeft--;

            if (guess == secret) {
                int points = calculatePoints(attemptsUsed);
                scoreBoard.addWin(points);
                io.info(
                        "Correct! The number was " + secret + ".\n\n" +
                        "Attempts used: " + attemptsUsed + "\n" +
                        "Points earned: " + points + "\n" +
                        "Total score: " + scoreBoard.getTotalScore()
                );
                return true;
            } else if (guess < secret) {
                io.info("Too low!" + (attemptsLeft > 0 ? " Attempts left: " + attemptsLeft : ""));
            } else {
                io.info("Too high!" + (attemptsLeft > 0 ? " Attempts left: " + attemptsLeft : ""));
            }
        }

        scoreBoard.addLoss();
        io.info("No attempts left. You lost this round.\nThe number was: " + secret);
        return false;
    }

    private int nextSecretNumber() {
        // inclusive range [min, max]
        return config.minNumber + random.nextInt(config.maxNumber - config.minNumber + 1);
    }

    /**
     * Example scoring:
     * - Max points if guessed on first try
     * - Linearly decreasing points as attempts increase
     */
    private int calculatePoints(int attemptsUsed) {
        int max = 100;
        int min = 10;
        int span = config.maxAttemptsPerRound - 1;
        if (span <= 0) return max;

        double t = (attemptsUsed - 1) / (double) span; // 0..1
        int points = (int) Math.round(max - t * (max - min));
        return Math.max(points, min);
    }
}

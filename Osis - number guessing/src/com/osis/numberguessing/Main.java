package com.osis.numberguessing;

public final class Main {
    public static void main(String[] args) {
        GameConfig config = GameConfig.defaults();
        new NumberGuessingGame(config).start();
    }
}

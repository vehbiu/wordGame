package me.vehbi.wordgame.game;

import java.util.ArrayList;

public final class Game {
    public final static ArrayList<Round> roundHistory = new ArrayList<>();
    public static Difficulty difficulty = Difficulty.EASY;
    public static Round getCurrentRound() {
        return roundHistory.get(roundHistory.size() - 1);
    }
    public static int points;

    public static void startNewRound() {
        Round round = new Round(difficulty);
        roundHistory.add(round);
    }

}

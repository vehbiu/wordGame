package me.vehbi.wordgame.game;

public enum Difficulty {
    EASY, MEDIUM, HARD;

    public static Difficulty fromString(String name) {
        return switch (name.toLowerCase()) {
            case "medium" -> MEDIUM;
            case "hard" -> HARD;
            default -> EASY;
        };
    }

    public int getRowCount() {
        return switch (this) {
            case EASY -> 5;
            case MEDIUM -> 4;
            case HARD -> 3;
        };
    }

    public int getMaxTime() {
        return switch (this) {
            case EASY -> 60;
            case MEDIUM -> 45;
            case HARD -> 30;
        };
    }
}

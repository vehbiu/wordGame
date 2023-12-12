package me.vehbi.wordgame.game;

import me.vehbi.wordgame.store.Words;
import me.vehbi.wordgame.util.TimeUtil;

import java.util.ArrayList;

public class Round {
    private final String word;
    private final int maxGuesses;
    private int startedAt;
    private final ArrayList<String> guesses = new ArrayList<>();
    private int maxTime;

    public Round(Difficulty difficulty) {
        this.maxGuesses = difficulty.getRowCount();
        this.word = Words.getRandomWord();
        this.maxTime = difficulty.getMaxTime();
        System.out.println("Word: " + word);
    }

    public boolean won() {
        if (guesses.isEmpty()) return false;
        return guesses.get(guesses.size() - 1).equals(word);
    }

    public boolean lost() {
        if (guesses.isEmpty()) return false;
        if (startedAt == 0) return false;
        return (guesses.size() >= maxGuesses) || (startedAt + maxTime < TimeUtil.unix());
    }

    public int getTimeLeft() {
        if (startedAt == 0) return maxTime;
        return (int) (startedAt + maxTime - TimeUtil.unix());
    }

//   private boolean isOver() {
//       return (guesses.size() >= maxGuesses) || (startedAt + 60 < (System.currentTimeMillis() / 1000)) || won();
//   }

    public int getGuessAmt() {
        return guesses.size();
    }

    public void addGuess(String word) {
        guesses.add(word);
        if (guesses.size() == 1) {
            startedAt = TimeUtil.unix();
        }
    }

    public int getStartedAt() {
        return startedAt;
    }

    public ArrayList<String> getGuesses() {
        return guesses;
    }

    public final String getWord() {
        return word;
    }

    public int getMaxGuesses() {
        return maxGuesses;
    }
}

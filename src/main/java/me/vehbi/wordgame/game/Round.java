package me.vehbi.wordgame.game;

import me.vehbi.wordgame.store.Words;

import java.util.ArrayList;

public class Round {
   private final String word;
   private final int maxGuesses;
    private final ArrayList<String> guesses = new ArrayList<>();

   public Round(Difficulty difficulty) {
       this.maxGuesses = difficulty.getRowCount();
       this.word = Words.getRandomWord();
       System.out.println("Word: " + word);
   }

   public boolean won() {
       if (guesses.isEmpty()) return false;
       return guesses.get(guesses.size() - 1).equals(word);
   }

    public int getGuessAmt() {
       return guesses.size();
    }

    public void addGuess(String word) {
       guesses.add(word);
    }

    public ArrayList<String> getGuesses() {
        return guesses;
    }

    public final String getWord() {
        return word;
    }
}

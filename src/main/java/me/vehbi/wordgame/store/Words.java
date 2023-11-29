package me.vehbi.wordgame.store;

import me.vehbi.wordgame.util.FileUtil;

import java.util.Arrays;
import java.util.Objects;

public final class Words {
    private final static String FILE_PATH = "src/main/resources/words.txt";
    public final static String[] words = FileUtil.readFile(FILE_PATH).split("\n");

    public static String getRandomWord() {
        return words[(int) (Math.random() * words.length)];
    }

    public static boolean isValid(String word) {
        if (word.length() != 5) return false;
        return Arrays.asList(words).contains(word.toLowerCase());
    }
}

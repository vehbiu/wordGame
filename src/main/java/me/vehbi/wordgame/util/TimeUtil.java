package me.vehbi.wordgame.util;

public final class TimeUtil {
    public static int unix() {
        return (int) (System.currentTimeMillis() / 1000);
    }
}

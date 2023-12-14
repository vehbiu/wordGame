package me.vehbi.wordgame.util;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;


public final class FileUtil {
//    public static boolean fileExists(String path) {
//        return new File(path).exists();
//    }
    public static String readFile(String path) {
        File file = new File(path);
        StringBuilder sb = new StringBuilder();
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                sb.append(scanner.nextLine()).append("\n");
            }
        } catch (FileNotFoundException ignored) {
        }
        return sb.toString();
    }
//    public static void writeFile(String path, String content) {
//        try {
//            File file = new File(path);
//            if (!file.exists()) {
//                boolean success = file.createNewFile();
//                if (!success) throw new IOException("Unable to create file");
//            }
//            FileWriter writer = new FileWriter(path);
//            writer.write(content);
//            writer.close();
//        } catch (Exception ignored) {}
//    }

}
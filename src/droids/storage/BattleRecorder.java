package droids.storage;

import java.io.*;

public class BattleRecorder {

    public static void save(String battleLog, String filename) throws IOException {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write(battleLog);
        }
    }

    public static String load(String filename) throws IOException {
        return new String(java.nio.file.Files.readAllBytes(
                java.nio.file.Paths.get(filename)));
    }
}
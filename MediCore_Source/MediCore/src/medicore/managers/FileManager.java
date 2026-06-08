package medicore.managers;

import java.io.*;
import java.nio.file.*;

public class FileManager {

    public static void save(String filePath, Object data) {
        try {
            Path path = Paths.get(filePath);
            Files.createDirectories(path.getParent());
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
                oos.writeObject(data);
            }
        } catch (IOException e) {
            System.out.println("⚠️ Could not save data to " + filePath + ": " + e.getMessage());
        }
    }

    public static Object load(String filePath) {
        File file = new File(filePath);
        if (!file.exists()) return null;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            return ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("⚠️ Could not load data from " + filePath + ": " + e.getMessage());
            return null;
        }
    }

    public static void exportToText(String filePath, String content) {
        try {
            Path path = Paths.get(filePath);
            Files.createDirectories(path.getParent());
            Files.writeString(path, content);
            System.out.println("✅ Exported to: " + filePath);
        } catch (IOException e) {
            System.out.println("⚠️ Export failed: " + e.getMessage());
        }
    }
}

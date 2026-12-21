package my_sexteenth_home_task.GameProgress;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class Main {
    public static void main(String[] args) {

        GameProgress save1 = new GameProgress(100, 3, 5, 120.5);
        GameProgress save2 = new GameProgress(80, 1, 2, 45.0);
        GameProgress save3 = new GameProgress(55, 5, 9, 300.7);

        String savegamesDir = "C://Games//savegames";

        List<String> savedFiles = new ArrayList<>();
        savedFiles.add(savegamesDir + "//save1.dat");
        savedFiles.add(savegamesDir + "//save2.dat");
        savedFiles.add(savegamesDir + "//save3.dat");

        saveGame(savedFiles.get(0), save1);
        saveGame(savedFiles.get(1), save2);
        saveGame(savedFiles.get(2), save3);

        String zipPath = savegamesDir + "//zip.zip";
        zipFiles(zipPath, savedFiles);

        for (String filePath : savedFiles) {
            File file = new File(filePath);
            if (file.delete()) {
                System.out.println("Файл удалён: " + file.getName());
            } else {
                System.out.println("Не удалось удалить: " + file.getName());
            }
        }
    }

    public static void saveGame(String path, GameProgress progress) {
        try (FileOutputStream fos = new FileOutputStream(path);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(progress);
        } catch (IOException e) {
            System.out.println("Ошибка при сохранении: " + e.getMessage());
        }
    }

    public static void zipFiles(String zipPath, List<String> files) {
        try (ZipOutputStream zout = new ZipOutputStream(new FileOutputStream(zipPath))) {
            for (String filePath : files) {
                File file = new File(filePath);
                try (FileInputStream fis = new FileInputStream(file)) {
                    ZipEntry entry = new ZipEntry(file.getName());
                    zout.putNextEntry(entry);
                    byte[] buffer = new byte[1024];
                    int length;
                    while ((length = fis.read(buffer)) > 0) {
                        zout.write(buffer, 0, length);
                    }
                    zout.closeEntry();
                } catch (IOException e) {
                    System.out.println("Ошибка при упаковке " + filePath + ": " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("После этого архива: " + e.getMessage());
        }
    }
}


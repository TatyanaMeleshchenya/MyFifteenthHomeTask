package my_sexteenth_home_task.Games;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {

        File games = new File("C://Games");
        File src = new File(games, "src");
        File main = new File(src, "main");
        File test = new File(src, "test");
        File res = new File(games, "res");
        File drawables = new File(res, "drawables");
        File vectors = new File(res, "vectors");
        File icons = new File(res, "icons");
        File savegames = new File(games, "savegames");
        File temp = new File(games, "temp");
        File tempTxt = new File(temp, "temp.txt");
        File mainJava = new File(main, "Main.java");
        File utilsJava = new File(main, "Utils.java");

        StringBuilder log = new StringBuilder();

        log.append(logDir(games, "Games"));
        log.append(logDir(src, "src"));
        log.append(logDir(main, "main"));
        log.append(logDir(test, "test"));
        log.append(logDir(res, "res"));
        log.append(logDir(drawables, "drawables"));
        log.append(logDir(vectors, "vectors"));
        log.append(logDir(icons, "icons"));
        log.append(logDir(savegames, "savegames"));
        log.append(logDir(temp, "temp"));

        log.append(logFile(tempTxt));
        log.append(logFile(mainJava));
        log.append(logFile(utilsJava));

        try (FileWriter writer = new FileWriter(tempTxt)) {
            writer.write(log.toString());
        } catch (IOException e) {
            System.out.println("Ошибка при записи лога: " + e.getMessage());
        }

        System.out.println("Установка завершена. Лог записан в temp.txt");
    }

    static String logDir(File dir, String name) {
        if (dir.mkdir() || dir.exists()) {
            return "Директория " + name + " создана успешно\n";
        }
        return "Не удалось создать директорию " + name + "\n";
    }

    static String logFile(File file) {
        try {
            if (file.createNewFile() || file.exists()) {
                return "Файл " + file.getName() + " создан успешно\n";
            }
            return "Не удалось создать файл " + file.getName() + "\n";
        } catch (IOException e) {
            return "Ошибка при создании файла " + file.getName() + ": " + e.getMessage() + "\n";
        }
    }
}


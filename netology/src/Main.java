import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        StringBuilder log = new StringBuilder();
        log.append(makeDirectory("D:\\Games", "src"));
        log.append(makeDirectory("D:\\Games", "res"));
        log.append(makeDirectory("D:\\Games", "savegames"));
        log.append(makeDirectory("D:\\Games", "temp"));

        log.append(makeDirectory("D:\\Games\\src", "main"));
        log.append(makeDirectory("D:\\Games\\src", "test"));

        log.append(createFile("D:\\Games\\src\\main", "Main.java"));
        log.append(createFile("D:\\Games\\src\\main", "Utils.java"));

        log.append(makeDirectory("D:\\Games\\res", "drawables"));
        log.append(makeDirectory("D:\\Games\\res", "vectors"));
        log.append(makeDirectory("D:\\Games\\res", "icons"));

        log.append(createFile("D:\\Games\\temp", "temp.txt"));

        try (FileWriter writer = new FileWriter("D:\\Games\\temp\\temp.txt")) {
            writer.write(log.toString());
            writer.flush();
        }
        catch (IOException e) {
            System.out.println("Ошибка при записи файла: " + e.getMessage());
        }
    }
    public static String makeDirectory (String parentPath, String name) {
        File directory = new File (parentPath, name);
        if (directory.mkdir()) {
            return "Директория " + name + " создана успешно!\n";
        }
        else {
            return "Не удалось создать директорию " + name + "\n";
        }
    }
    public static String createFile (String parentPath, String name) {
        File file = new File (parentPath, name);
        try {
            if (file.createNewFile()) {
                return "Файл " + name + " был создан!\n";
            }
        }
        catch (IOException e) {
            return "Ошибка создания файла: " + e.getMessage() + "\n";
        }
        return "Файл уже существует.\n";
    }
}
package lab3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class Backup {
    private Path file;

    public Backup(String fileName) {
        file = Path.of(fileName);
    }

    public void createCopy() {
        if (!Files.isRegularFile(file)) {
            System.out.println("Файл не найден: " + file);
            return;
        }

        Path copy = file.resolveSibling("copy_" + file.getFileName());
        try {
            Files.copy(file, copy, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Исходный файл: " + file);
            System.out.println("Резервная копия: " + copy);
        } catch (IOException e) {
            System.out.println("Ошибка копирования: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Backup backup = new Backup("text.txt");
        backup.createCopy();
    }
}

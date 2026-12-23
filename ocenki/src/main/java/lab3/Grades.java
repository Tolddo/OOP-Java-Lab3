package lab3;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class Grades {
    private Path file;

    public Grades(String fileName) {
        file = Path.of(fileName);
    }

    public void addStudent(String name, int[] marks) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(file,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
            writer.write(name);
            for (int mark : marks) {
                writer.write(";" + mark);
            }
            writer.newLine();
        }
    }

    public void showAverages() throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(file)) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length < 2) {
                    continue;
                }

                double sum = 0;
                for (int i = 1; i < parts.length; i++) {
                    sum += Integer.parseInt(parts[i].trim());
                }
                double average = sum / (parts.length - 1);
                System.out.printf("%s: %.2f%n", parts[0], average);
            }
        }
    }

    public static void main(String[] args) {
        Grades grades = new Grades("ocenki.txt");
        try {
            if (Files.notExists(grades.file)) {
                grades.addStudent("Иванов", new int[]{5, 4, 5, 4});
                grades.addStudent("Петров", new int[]{3, 5, 4});
                grades.addStudent("Сидорова", new int[]{5, 5, 4, 5});
            }
            System.out.println("Средний балл каждого студента:");
            grades.showAverages();
        } catch (IOException e) {
            System.out.println("Ошибка работы с файлом: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("В файле есть некорректная оценка.");
        }
    }
}

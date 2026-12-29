package io;

import collection.StudentList;
import logger.AppLogger;
import model.Student;

import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;

public class InputManualData {

    public static StudentList getStudentsFromConsole(int size) throws IOException {
        StudentList studentsList = new StudentList();
        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < size; i++) {
            System.out.println("\n--- Запись " + (i + 1) + " из " + size + " ---");
            Student student = readOneStudent(scanner);

            try {
                studentsList.add(student);
            } catch (IllegalArgumentException e) {
                AppLogger.logError(e.getMessage(), e);
                System.out.println("Не удалось добавить запись в коллекцию: " + e.getMessage());
            }
        }

        return studentsList;
    }

    private static Student readOneStudent(Scanner scanner) {
        while (true) {
            String groupId = readGroupId(scanner);
            float avgScore = readAvgScore(scanner);
            int recordBookNum = readRecordBookNum(scanner);

            try {
                return new Student.Builder()
                        .groupId(groupId)
                        .averageScore(avgScore)
                        .recordBookNum(recordBookNum)
                        .build();
            } catch (Exception e) {
                AppLogger.logError(e.getMessage(), e);
                System.out.println("Ошибка создания объекта: " + e.getMessage());
                System.out.println("Повторите ввод всех трёх значений.");
            }
        }
    }

    private static String readGroupId(Scanner scanner) {
        while (true) {
            System.out.print("Введите группу в формате [АА-123]: ");
            String line = scanner.nextLine();

            if (line == null) {
                throw new IllegalStateException("Ввод прерван (EOF)");
            }
            if (line.trim().isEmpty()) {
                System.out.println("Строка не должна быть пустой или состоять только из пробелов.");
                continue;
            }

            return line.toUpperCase(Locale.ROOT);
        }
    }

    private static float readAvgScore(Scanner scanner) {
        while (true) {
            System.out.print("Введите средний балл (диапазон 1.00–5.00, разделитель точка): ");
            String line = scanner.nextLine();

            if (line == null) {
                throw new IllegalStateException("Ввод прерван (EOF)");
            }
            if (line.trim().isEmpty()) {
                System.out.println("Значение не должно быть пустым.");
                continue;
            }

            float value;
            try {
                value = Float.parseFloat(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Это не число. Повторите ввод.");
                continue;
            }

            if (Float.isNaN(value) || Float.isInfinite(value)) {
                System.out.println("Значение должно быть конечным числом.");
                continue;
            }
            if (value < 1.00f || value > 5.00f) {
                System.out.println("Значение должно быть в диапазоне от 1.00 до 5.00.");
                continue;
            }

            return value;
        }
    }

    private static int readRecordBookNum(Scanner scanner) {
        while (true) {
            System.out.print("Введите номер зачётки (положительное целое число): ");
            String line = scanner.nextLine();

            if (line == null) {
                throw new IllegalStateException("Ввод прерван (EOF)");
            }
            if (line.trim().isEmpty()) {
                System.out.println("Значение не должно быть пустым.");
                continue;
            }

            int value;
            try {
                value = Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Это не целое число. Повторите ввод.");
                continue;
            }

            if (value <= 0) {
                System.out.println("Значение должно быть положительным.");
                continue;
            }

            return value;
        }
    }
}
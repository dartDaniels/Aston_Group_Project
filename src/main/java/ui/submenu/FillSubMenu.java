package ui.submenu;

import collection.StudentList;
import io.FakeDataGenerator;
import io.InputFileReader;
import io.InputManualData;
import logger.AppLogger;
import ui.util.MenuUtils;

import java.io.IOException;
import java.util.Scanner;

public class FillSubMenu {

    public StudentList fillCollection(Scanner scanner) {
        while (true) {
            System.out.println("\n-- Выбор способа заполнения --");
            System.out.println("1. Вручную");
            System.out.println("2. Случайно");
            System.out.println("3. Из файла");
            System.out.println("0. Отмена (вернуться в меню)");
            int choice = MenuUtils.readInt(scanner, "Ваш выбор: ", 0, 3);

            if (choice == 0) {
                System.out.println("Заполнение коллекции отменено.");
                return null;
            }

            try {
                StudentList result = switch (choice) {
                    case 1 -> InputManualData.getStudentsFromConsole(
                            MenuUtils.readInt(scanner, "Укажите размер коллекции: ", 1, 100), scanner
                    );
                    case 2 -> FakeDataGenerator.getRandomStudents(
                            MenuUtils.readInt(scanner, "Укажите размер коллекции: ", 1, 100)
                    );
                    case 3 -> InputFileReader.getStudentsFromFile();
                    default -> throw new IllegalStateException("Неверный выбор: " + choice);
                };

                if (result == null || result.isEmpty()) {
                    System.out.println("Внимание: коллекция пуста (возможно, все записи были невалидными).");
                } else {
                    System.out.println("Успешно загружено элементов: " + result.size());
                }
                return result;

            } catch (IOException e) {
                System.err.println("Ошибка при работе с данными: " + e.getMessage());
                AppLogger.logError("Ошибка в FillSubMenu при получении данных", e);
                System.out.println("Попробуйте выбрать другой способ или отмените операцию.");
            }
        }
    }
}

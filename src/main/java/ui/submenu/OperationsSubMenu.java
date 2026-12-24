package ui.submenu;

import collection.StudentList;
import counting.*;
import io.ResultFileWriter;
import ui.util.MenuUtils;
import java.util.List;
import java.util.Scanner;

public class OperationsSubMenu {
    private final ResultFileWriter fileWriter;
    private List<String> lastSearchResult = null;

    public OperationsSubMenu(ResultFileWriter fileWriter) {
        this.fileWriter = fileWriter;
    }

    public void countElement(StudentList students, Scanner scanner) {
        if (MenuUtils.isEmptyOrNull(students)) return;

        System.out.println("\n-- Выбор поля для поиска --");
        System.out.println("1. Номер группы (строка, до 10 символов)");
        System.out.println("2. Средний балл");
        System.out.println("3. Номер зачетной книжки");
        int choice = MenuUtils.readInt(scanner, "Ваш выбор: ", 1, 3);

        System.out.println("Введите искомое значение: ");
        String element = scanner.nextLine().trim();

        CountingStrategy strategy = switch (choice) {
            case 1 -> new CountingByGroupIdStrategy();
            case 2 -> new CountingByAvgScoreStrategy();
            case 3 -> new CountingByRecordBookNumStrategy();
            default -> throw new IllegalArgumentException();
        };
        StudentService service = new StudentService(students, strategy);
        int count = service.printStudentCountElement(element);

        String fieldName = switch (choice) {
            case 1 -> "номер группы";
            case 2 -> "средний балл";
            case 3 -> "номер зачетной книжки";
            default -> "неизвестное поле";
        };

        lastSearchResult = List.of(
                "Поле поиска: " + fieldName,
                "Искомое значение: " + element,
                "Найдено совпадений: " + count
        );
    }

    public void saveSearchResultToFile() {
        if (lastSearchResult == null) {
            System.out.println("Нет результата поиска. Сначала выполните поиск (пункт 6).");
            return;
        }
        fileWriter.append("Результат поиска", lastSearchResult);
        System.out.println("Результат записан в файл.");
    }

    public void saveCollectionToFile(StudentList students) {
        if (MenuUtils.isEmptyOrNull(students)) return;
        fileWriter.append("Сохранение коллекции", students);
        System.out.println("Коллекция записана в файл.");
    }
}

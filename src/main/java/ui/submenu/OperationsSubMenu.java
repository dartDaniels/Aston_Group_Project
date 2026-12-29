package ui.submenu;

import collection.StudentList;
import counting.CountingStrategy;
import counting.StudentService;
import io.ResultFileWriter;
import ui.util.MenuUtils;

import java.util.List;
import java.util.Scanner;

public class OperationsSubMenu {
    private final ResultFileWriter fileWriter;
    private List<String> lastSearchResult;

    public OperationsSubMenu(ResultFileWriter fileWriter) {
        this.fileWriter = fileWriter;
    }

    public void countElement(StudentList students, Scanner scanner) {
        if (MenuUtils.isEmptyOrNull(students)) return;
        System.out.println("-- Выбор поля для поиска --");
        CountingStrategy strategy = MenuUtils.chooseCountingStrategy(scanner);

        System.out.println("Введите искомое значение: ");
        String element = MenuUtils.readNonEmptyString(scanner, "Введите искомое значение: ");

        StudentService service = new StudentService(students, strategy);
        int count = service.printStudentCountElement(element);

        String fieldName = MenuUtils.describeCountingStrategy(strategy);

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
    public void resetSearchResult() {
        lastSearchResult = null;
    }
}

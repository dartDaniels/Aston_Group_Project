package ui.submenu;

import collection.StudentList;
import logger.AppLogger;
import model.Student;
import sorting.EvenElementsSort;
import sorting.RecordBookNumComparator;
import sorting.SortContext;
import sorting.SortingStrategy;
import ui.util.MenuUtils;

import java.util.Comparator;
import java.util.Scanner;

public class SortSubMenu {
    private SortContext sortContext;
    private StudentList currentStudents;

    public StudentList sortCollection(StudentList students, Scanner scanner) {
        if (MenuUtils.isEmptyOrNull(students)) return students;

        SortingStrategy strategy = MenuUtils.chooseSortStrategy(scanner);
        Comparator<Student> cmp = MenuUtils.chooseComparator(scanner);

        StudentList sorted = runSort(students, strategy, cmp);

        System.out.println("Сортировка выполнена по " + MenuUtils.describeComparator(cmp));
        MenuUtils.printCollection(sorted);
        return sorted;
    }

    public StudentList sortEvenOdd(StudentList students) {
        if (MenuUtils.isEmptyOrNull(students)) return students;

        SortingStrategy strategy = new EvenElementsSort();
        Comparator<Student> cmp = new RecordBookNumComparator();

        StudentList sorted = runSort(students, strategy, cmp);

        System.out.println("Четные зачетки отсортированы в натуральном порядке.");
        System.out.println("Нечетные зачетки остались на исходных позициях.");
        MenuUtils.printCollection(sorted);
        return sorted;
    }

    private StudentList runSort(StudentList students, SortingStrategy strategy, Comparator<Student> cmp) {
        if (students == null) {
            AppLogger.logError("Попытка сортировки: коллекция студентов равна null", null);
            System.out.println("Ошибка: коллекция студентов не загружена.");
            return new StudentList();
        }
        if (strategy == null) {
            AppLogger.logError("Попытка сортировки: стратегия равна null", null);
            System.out.println("Ошибка: не выбрана стратегия сортировки.");
            return students;
        }
        if (cmp == null) {
            AppLogger.logError("Попытка сортировки: компаратор равен null", null);
            System.out.println("Ошибка: не выбрано поле для сортировки.");
            return students;
        }

        if (sortContext == null || currentStudents != students) {
            sortContext = new SortContext(students, strategy);
            currentStudents = students;
        } else {
            sortContext.setStrategy(strategy);
        }
        return sortContext.sort(cmp);
    }
}

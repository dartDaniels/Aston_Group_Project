package ui.submenu;

import collection.StudentList;
import logger.AppLogger;
import model.Student;
import sorting.MergeSort;
import sorting.SortContext;
import sorting.SortingStrategy;
import ui.util.MenuUtils;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.function.Function;
import java.util.stream.StreamSupport;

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
//TODO
    public StudentList sortEvenOdd(StudentList students, Scanner scanner) {
        if (MenuUtils.isEmptyOrNull(students)) return students;

        SortingStrategy base = MenuUtils.chooseSortStrategy(scanner);
        Comparator<Student> cmp = MenuUtils.chooseComparator(scanner);

        Function<Student, Integer> extractor = Student::getRecordBookNum;

        System.out.println("ЗАГЛУШКА Чет/нечет сортировка выполнена");

        return students; //заглушка, тут надо возвращать отсор
    }

    private StudentList runSort(StudentList students, SortingStrategy strategy, Comparator<Student> cmp) {
        if (students == null) {
            AppLogger.logError("Попытка сортировки: коллекция студентов равна null",
                    new IllegalArgumentException("students == null"));
            System.out.println("Ошибка: коллекция студентов не загружена.");
            return new StudentList();
        }
        if (strategy == null) {
            AppLogger.logError("Попытка сортировки: стратегия равна null",
                    new IllegalArgumentException("strategy == null"));
            System.out.println("Ошибка: не выбрана стратегия сортировки.");
            return students;
        }
        if (cmp == null) {
            AppLogger.logError("Попытка сортировки: компаратор равен null",
                    new IllegalArgumentException("cmp == null"));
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

package ui.submenu;

import collection.StudentList;
import model.Student;
import ui.util.MenuUtils;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.function.Function;
import java.util.stream.StreamSupport;

public class SortSubMenu {

    //ДЛЯ ЗАГЛУШКИ TODO


    public void sortCollection(StudentList students, Scanner scanner) {
        if (MenuUtils.isEmptyOrNull(students)) return;

        MenuUtils.SortStrategy strategy = MenuUtils.chooseSortStrategy(scanner);
        MenuUtils.StudentComparator cmp = MenuUtils.chooseComparator(scanner);

        System.out.println("Сортировка выполнена ("  + " по " + cmp.describe() + ").");
        MenuUtils.printCollection(students);
        System.out.println("ЗАГЛУШКА. тут типа отсортировалась коллекция");
        MenuUtils.printCollection(students);
    }

    public void sortEvenOdd(StudentList students, Scanner scanner) {
        if (MenuUtils.isEmptyOrNull(students)) return;

        MenuUtils.SortStrategy base = MenuUtils.chooseSortStrategy(scanner);
        MenuUtils.StudentComparator cmp = MenuUtils.chooseComparator(scanner);
        Function<Student, Integer> extractor = Student::getRecordBookNum;

        System.out.println("Чёт/нечёт сортировка выполнена (" +   " по номеру зачётной книжки).");
        MenuUtils.printCollection(students);
    }
}

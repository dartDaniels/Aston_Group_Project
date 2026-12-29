package ui.util;

import collection.StudentList;
import counting.CountingByAvgScoreStrategy;
import counting.CountingByGroupIdStrategy;
import counting.CountingByRecordBookNumStrategy;
import counting.CountingStrategy;
import model.Student;
import sorting.*;

import java.util.Comparator;
import java.util.Scanner;

public final class MenuUtils {
    private MenuUtils() {
    }

    public static int readInt(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int input = Integer.parseInt(scanner.nextLine().trim());
                if (input >= min && input <= max) return input;
                System.out.println("Значение должно быть в диапазоне [" + min + ".." + max + "]");
            } catch (NumberFormatException e) {
                System.out.println("Ожидается целое число");
            }
        }
    }

    public static boolean isEmptyOrNull(StudentList students) {
        if (students == null || !students.iterator().hasNext()) {
            System.out.println("Коллекция пуста.");
            return true;
        }
        return false;
    }

    public static void printCollection(StudentList students) {
            if (isEmptyOrNull(students)) {
                return;
            }
         int index = 1;
            for (Student student : students) {
                System.out.println(index++ + ": " + student);
            }
    }


    public static SortingStrategy chooseSortStrategy(Scanner scanner) {
        System.out.println(" 1. Слиянием (MergeSort)");
//        System.out.println(" 2. Быстрая (QuickSort)");
//        System.out.println(" 3. Пирамидальная (HeapSort)");
        int c = readInt(scanner, "Выбор алгоритма: ", 1, 1); //TODO поменять потом на 3
        return switch (c) {
            case 1 -> new MergeSort();
//            case 2 -> new QuickSort();
//            case 3 -> new HeapSort();
            default -> throw new IllegalStateException();
        };
    }

    public static Comparator<Student> chooseComparator(Scanner scanner) {
        System.out.println(" 1. По номеру группы");
        System.out.println(" 2. По среднему баллу");
        System.out.println(" 3. По номеру зачётной книжки");
        int c = readInt(scanner, "Выбор поля: ", 1, 3);
        return switch (c) {
            case 1 -> new GroupIdComparator();
            case 2 -> new AverageScoreComparator();
            case 3 -> new RecordBookNumComparator();
            default -> throw new IllegalStateException();
        };
    }

    public static String describeComparator(Comparator<Student> cmp) {
        if (cmp instanceof GroupIdComparator) return "номеру группы";
        if (cmp instanceof AverageScoreComparator) return "среднему баллу";
        if (cmp instanceof RecordBookNumComparator) return "номеру зачетной книжки";
        return "неизвестному полю";
    }

    public static CountingStrategy chooseCountingStrategy(Scanner scanner) {
        System.out.println(" 1. Номер группы (строка, до 10 символов)");
        System.out.println(" 2. Средний балл");
        System.out.println(" 3. Номер зачётной книжки");
        int c = readInt(scanner, "Выбор поля для поиска: ", 1, 3);
        return switch (c) {
            case 1 -> new CountingByGroupIdStrategy();
            case 2 -> new CountingByAvgScoreStrategy();
            case 3 -> new CountingByRecordBookNumStrategy();
            default -> throw new IllegalStateException();
        };
    }

    public static String describeCountingStrategy(CountingStrategy strategy) {
        if (strategy instanceof CountingByGroupIdStrategy) return "номер группы";
        if (strategy instanceof CountingByAvgScoreStrategy) return "средний балл";
        if (strategy instanceof CountingByRecordBookNumStrategy) return "номер зачётной книжки";
        return "неизвестное поле";
    }

    public static String readNonEmptyString(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if(!input.isEmpty()) return input;
            System.out.println("Значение не может быть пустым. Повторите ввод.");
        }
    }
}
package ui.util;

import collection.StudentList;
import model.Student;

import java.util.Comparator;
import java.util.Scanner;

public class MenuUtils {
    private MenuUtils() {
    }

    public static int readInt(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            System.out.println(prompt);
            try {
                int input = Integer.parseInt(scanner.nextLine().trim());
                if (input >= min && input <= max) {
                    return input;
                }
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
        if (isEmptyOrNull(students)) return;

        int i = 1;
        for (Student student : students) {
            System.out.println(i++ + ". " + student);
        }
    }

    //заглшка
    public static class SortStrategy implements Comparator<Student> {

        @Override
        public int compare(Student s1, Student s2) {
            if (s1 == s2) return 0;
            if (s1 == null) return -1;
            if (s2 == null) return 1;

            int groupCompare = s1.getGroupId().compareTo(s2.getGroupId());
            if (groupCompare != 0) {
                return groupCompare;
            }
            return Integer.compare(s1.getRecordBookNum(), s2.getRecordBookNum());
        }
    }

    public static SortStrategy chooseSortStrategy(Scanner scanner) {
        System.out.println(" 1. Пузырьковая");
        System.out.println(" 2. Быстрая");
        int c = readInt(scanner, "Выбор алгоритма: ", 1, 2);
        return switch (c) {
            case 1 -> new SortStrategy();
            case 2 -> new SortStrategy();
            default -> throw new IllegalStateException();
        };
    }

    public static StudentComparator chooseComparator(Scanner scanner) {
        System.out.println(" 1. По номеру группы");
        System.out.println(" 2. По среднему баллу");
        System.out.println(" 3. По номеру зачётной книжки");
        int c = readInt(scanner, "Выбор поля: ", 1, 3);
        return switch (c) {
            case 1 -> StudentComparator.byGroup();
            case 2 -> StudentComparator.byGrade();
            case 3 -> StudentComparator.byRecordBook();
            default -> throw new IllegalStateException();
        };
    }

    //ЗАГЛУШКА TODO
    public static class StudentComparator implements Comparator<Student> {
        private final String description;
        private final Comparator<Student> comparator;

        private StudentComparator(String description, Comparator<Student> comparator) {
            this.description = description;
            this.comparator = comparator;
        }

        public static StudentComparator byGroup() {
            return new StudentComparator("номеру группы", Comparator.comparing(Student::getGroupId));
        }

        public static StudentComparator byGrade() {
            return new StudentComparator("среднему баллу", Comparator.comparingDouble(Student::getAverageScore));
        }

        public static StudentComparator byRecordBook() {
            return new StudentComparator("номеру зачётной книжки", Comparator.comparingInt(Student::getRecordBookNum));
        }

        public String describe() {
            return description;
        }

        @Override
        public int compare(Student s1, Student s2) {
            return comparator.compare(s1, s2);
        }
    }
}
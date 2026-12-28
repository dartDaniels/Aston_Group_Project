package ui.util;

import collection.StudentList;
import model.Student;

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
}
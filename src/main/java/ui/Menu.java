package ui;

import collection.StudentList;
import io.ResultFileWriter;
import model.Student;
import ui.submenu.FillSubMenu;
import ui.submenu.OperationsSubMenu;
import ui.submenu.SortSubMenu;
import ui.util.MenuUtils;

import java.util.Scanner;
import java.util.function.Function;

import static ui.util.MenuUtils.readInt;

public class Menu {
    private final Scanner scanner = new Scanner(System.in);
    //studentValidator

    private final FillSubMenu fillSubMenu;
    private final SortSubMenu sortSubMenu;
    private final OperationsSubMenu operationsSubMenu;

    private StudentList students = new StudentList();



    public Menu() {
        ResultFileWriter fileWriter = new ResultFileWriter();
        this.fillSubMenu = new FillSubMenu(students); //TODO тут должен быть дата провайдер какой-то
        this.sortSubMenu = new SortSubMenu();
        this.operationsSubMenu = new OperationsSubMenu(fileWriter);
       //заглушка
        students.add(Student.builder()
                .groupId("GR-1013434345435")
                .averageScore(4.5f)
                .recordBookNum(100001)
                .build());

        students.add(Student.builder()
                .groupId("GR-20535435435435")
                .averageScore(3.8f)
                .recordBookNum(100002)
                .build());

        students.add(Student.builder()
                .groupId("GR-310535345345435")
                .averageScore(5.0f)
                .recordBookNum(100003)
                .build());
    }

    public void run() {
        System.out.println("=== Приложение сортировки студентов ===");
        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = MenuUtils.readInt(scanner, "Ваш выбор: ", 0, 7);
            switch (choice) {
                case 1 -> students = fillSubMenu.fillCollection(scanner);
                case 2 -> printCollectionFromMenu();
                case 3 -> sortSubMenu.sortCollection(students, scanner);
                case 4 -> sortSubMenu.sortEvenOdd(students, scanner);
                case 5 -> operationsSubMenu.saveCollectionToFile(students);
                case 6 -> operationsSubMenu.countElement(students, scanner);
                case 7 -> operationsSubMenu.saveSearchResultToFile();
                case 0 -> {
                    System.out.println("Выход из программы.");
                    running = false;
                }
            }
        }
    }

    private void printMainMenu() {
        System.out.println("\n--- Главное меню ---");
        System.out.println("1. Заполнить коллекцию");
        System.out.println("2. Показать текущую коллекцию");
        System.out.println("3. Отсортировать коллекцию");
        System.out.println("4. Сортировка чёт/нечет (доп. 1)");
        System.out.println("5. Сохранить коллекцию в файл");
        System.out.println("6. Многопоточный подсчёт (доп. 4)");
        System.out.println("7. Сохранить результат поиска в файл");
        System.out.println("0. Выход");
    }

    private void printCollectionFromMenu() {
        MenuUtils.printCollection(students);
    }
}

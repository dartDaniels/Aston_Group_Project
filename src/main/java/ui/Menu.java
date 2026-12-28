package ui;

import collection.StudentList;
import io.ResultFileWriter;
import ui.submenu.FillSubMenu;
import ui.submenu.OperationsSubMenu;
import ui.submenu.SortSubMenu;
import ui.util.MenuUtils;

import java.util.Scanner;

public class Menu {
    private final Scanner scanner = new Scanner(System.in);

    private final FillSubMenu fillSubMenu;
    private final SortSubMenu sortSubMenu;
    private final OperationsSubMenu operationsSubMenu;

    private StudentList students = new StudentList();

    public Menu() {
        this.fillSubMenu = new FillSubMenu();
        this.sortSubMenu = new SortSubMenu();
        this.operationsSubMenu = new OperationsSubMenu(new ResultFileWriter());
    }

    public void run() {
        System.out.println("=== Приложение сортировки студентов ===");
        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = MenuUtils.readInt(scanner, "Ваш выбор: ", 0, 7);
            switch (choice) {
                case 1 -> {
                    StudentList newStudentList = fillSubMenu.fillCollection(scanner);
                    if(!newStudentList.isEmpty()) {
                        students = newStudentList;
                    } else {
                        System.out.println("Если была предыдущая коллекция, то мы ее сохранили.");
                    }
                }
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
        System.out.println("4. Сортировка чет/нечет (доп. 1)");
        System.out.println("5. Сохранить коллекцию в файл");
        System.out.println("6. Многопоточный подсчёт (доп. 4)");
        System.out.println("7. Сохранить результат поиска в файл");
        System.out.println("0. Выход");
    }

    private void printCollectionFromMenu() {
        MenuUtils.printCollection(students);
    }
}

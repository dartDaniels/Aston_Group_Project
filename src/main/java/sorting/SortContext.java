package sorting;

import collection.StudentList;
import model.Student;

import java.util.Comparator;

public class SortContext {
    private SortingStrategy strategy;
    private final StudentList students;

    public SortContext(StudentList students, SortingStrategy strategy) {
        this.students = students;
        this.strategy = strategy;
    }

    public void setStrategy(SortingStrategy strategy) {
        this.strategy = strategy;
    }

    public StudentList sort(Comparator<Student> comparator) {
        return strategy.sortedList(students, comparator);
    }
}

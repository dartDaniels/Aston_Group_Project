package sorting;

import collection.StudentList;
import model.Student;

import java.util.Comparator;

public interface SortingStrategy {
    StudentList sortedList(StudentList list, Comparator<Student> comparator);
}

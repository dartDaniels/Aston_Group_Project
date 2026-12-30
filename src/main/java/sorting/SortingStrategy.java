package sorting;

import collection.StudentList;
import model.Student;

import java.util.Comparator;

public interface SortingStrategy {
    StudentList sortedList(StudentList listOfStudents, Comparator<Student> comparator);
}

package sorting;

import collection.StudentList;
import model.Student;

import java.util.Comparator;

public class EvenElementsSort implements SortingStrategy {
    @Override
    public StudentList sortedList(StudentList listOfStudents, Comparator<Student> comparator) {
        StudentList evenStudents = new StudentList();

        for (Student student : listOfStudents) {
            if (student.getRecordBookNum() % 2 == 0) {
                evenStudents.add(student);
            }
        }

        StudentList sortedEvenStudents =
                new QuickSort().sortedList(evenStudents, comparator);

        StudentList result = new StudentList();
        int evenIndex = 0;

        for (Student student : listOfStudents) {
            if (student.getRecordBookNum() % 2 != 0) {
                result.add(student);
            } else {
                result.add(sortedEvenStudents.get(evenIndex));
                evenIndex++;
            }
        }

        return result;
    }
}

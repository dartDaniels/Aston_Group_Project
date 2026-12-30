package sorting;

import collection.StudentList;
import model.Student;

import java.util.Comparator;

public class QuickSort implements SortingStrategy {

    @Override
    public StudentList sortedList(StudentList listOfStudents, Comparator<Student> comparator) {
        Student[] students = new Student[listOfStudents.size()];
        int index = 0;

        for (Student student : listOfStudents) {
            students[index] = student;
            index++;
        }

        quickSort(students, 0, students.length - 1, comparator);

        StudentList sortedList = new StudentList();

        for (Student student : students) {
            sortedList.add(student);
        }

        return sortedList;
    }

    private void quickSort(Student[] students, int low, int high, Comparator<Student> comparator) {
        if (low < high) {
            int partitionIndex = partition(students, low, high, comparator);
            quickSort(students, low, partitionIndex - 1, comparator);
            quickSort(students, partitionIndex, high, comparator);
        }

    }

    private int partition(Student[] students, int low, int high, Comparator<Student> comparator) {
        int pivotIndex = low + (high - low) / 2;
        Student pivot = students[pivotIndex];
        int i = low;
        int j = high;

        while (i <= j) {
            while (comparator.compare(students[i], pivot) < 0) {
                i++;
            }

            while (comparator.compare(students[j], pivot) > 0) {
                j--;
            }
            if (i <= j) {
                Student temp = students[i];
                students[i] = students[j];
                students[j] = temp;

                i++;
                j--;
            }
        }
        return i;
    }
}

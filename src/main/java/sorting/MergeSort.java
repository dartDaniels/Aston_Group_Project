package sorting;

import collection.StudentList;
import model.Student;

import java.util.Comparator;

public class MergeSort implements SortingStrategy {

    @Override
    public StudentList sortedList(StudentList listOfStudents, Comparator<Student> comparator) {
        Student[] students = new Student[listOfStudents.size()];
        int index = 0;

        for (Student student : listOfStudents) {
            students[index] = student;
            index++;
        }

        Student[] result = new Student[students.length];

        mergeSort(students, result, 0, students.length - 1, comparator);
        StudentList sortedList = new StudentList();

        for (Student student : students) {
            sortedList.add(student);
        }

        return sortedList;
    }

    private void mergeSort(Student[] students, Student[] result, int start, int end, Comparator<Student> comparator) {
        if (start >= end) {
            return;
        }

        int mid = start + (end - start) / 2;

        mergeSort(students, result, start, mid, comparator);
        mergeSort(students, result, mid + 1, end, comparator);

        merge(students, result, start, mid, end, comparator);

    }

    private void merge(Student[] students, Student[] result, int start,int mid, int end, Comparator<Student> comparator) {
        int i = start;
        int j = mid + 1;
        int k = start;

        while (i <= mid && j <= end) {
            if (comparator.compare(students[i], students[j]) <= 0) {
                result[k] = students[i];
                i++;
            } else {
                result[k] = students[j];
                j++;
            }
            k++;
        }

        while (i <= mid) {
            result[k] = students[i];
            i++;
            k++;
        }

        while (j <= end) {
            result[k] = students[j];
            j++;
            k++;
        }

        for (int n = start; n <= end; n++) {
            students[n] = result[n];
        }
    }
}

package sorting;

import collection.StudentList;
import model.Student;

import java.util.Comparator;

public class HeapSort implements SortingStrategy {

    @Override
    public StudentList sortedList(StudentList listOfStudents, Comparator<Student> comparator) {
        Student[] students = new Student[listOfStudents.size()];
        int index = 0;

        for (Student student : listOfStudents) {
            students[index] = student;
            index++;
        }

        heapSort(students, comparator);

        StudentList sortedList = new StudentList();

        for (Student student : students) {
            sortedList.add(student);
        }

        return sortedList;
    }

    private void heapSort(Student[] students, Comparator<Student> comparator) {
        buildMaxHeap(students, comparator);

        int heapSize = students.length;

        for (int i = students.length - 1; i > 0; i--) {
            Student temp = students[i];
            students[i] = students[0];
            students[0] = temp;

            heapSize--;

            heapify(students, 0, heapSize, comparator);
        }
    }

    private void buildMaxHeap(Student[] students, Comparator<Student> comparator) {
        int lastParent = students.length / 2 - 1;

        for (int i = lastParent; i >= 0; i--) {
            heapify(students, i, students.length, comparator);
        }
    }

    private void heapify(Student[] students, int parent, int heapSize, Comparator<Student> comparator) {
        int leftChild = 2 * parent + 1;
        int rightChild = 2 * parent + 2;

        int largest = parent;

        if (leftChild < heapSize && comparator.compare(students[leftChild], students[largest]) > 0) {
            largest = leftChild;
        }

        if (rightChild < heapSize && comparator.compare(students[rightChild], students[largest]) > 0) {
            largest = rightChild;
        }

        if (largest != parent) {
            Student temp = students[largest];
            students[largest] = students[parent];
            students[parent] = temp;
            heapify(students, largest, heapSize, comparator);
        }

    }
}

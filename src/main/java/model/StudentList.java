package model;

import java.util.*;
import java.util.function.Consumer;

public class StudentList<Student> implements Iterable<Student> {
    private Object[] students = new Object[10];
    private int size = 0;

    public void add(Student student) {
        if (size == students.length) {
            students = Arrays.copyOf(students, students.length * 2);
        }
        students[size++] = student;
    }

    public int size() {
        return size;
    }

    @Override
    public Iterator<Student> iterator() {
        return new Iterator<Student>() {
            private int index = 0;

            @Override
            public boolean hasNext() {
                return index < size;
            }

            @Override
            public Student next() {
                if(!hasNext()) {
                    throw new NoSuchElementException();
                }
                return (Student) students[index++];
            }
        };
    }

    @Override
    public void forEach(Consumer<? super Student> action) {
        Iterable.super.forEach(action);
    }

    @Override
    public Spliterator<Student> spliterator() {
        return Iterable.super.spliterator();
    }

}

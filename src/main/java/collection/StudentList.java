package collection;

import model.Student;

import java.util.*;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public class StudentList implements Iterable<Student> {
    private final static int INCAPACITY = 10;

    private Student[] students = new Student[INCAPACITY];
    private int size = 0;


    public void add(Student student) {
        checkNull(student);
        checkDuplicate(student, -1);

        if (size == students.length) {
            students = Arrays.copyOf(students, students.length * 2);
        }
        students[size++] = student;
    }

    public void set(int index, Student student) {
        checkNull(student);

        if (index < 0 || index >= size ) {
            throw new IndexOutOfBoundsException("Set за пределами массива");
        }

        checkDuplicate(student, index);

        students[index] = student;
    }

    /**                                                                                                                                                                                                                            │
     * Проверяет, что студента ещё нет в списке.
     *
     * @param student      добавляемый/заменяемый студент
     * @param excludeIndex индекс, который НЕ считается дубликатом
     *                     (при set — заменяемый элемент; при add — -1, т.к. исключать нечего) │
     */
    private void checkDuplicate(Student student, int excludeIndex) {
        IntStream.range(0, size).filter(i -> i != excludeIndex && student.equals(students[i])).forEach(i -> {
            throw new IllegalArgumentException("Такой студент уже есть в списке");
        });
    }

    public int size() { return size; }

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
                return students[index++];
            }
        };
    }

    public Student get(int index) {
        if(index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Get за пределами массива");
        }
        return students[index];
    }

    public Student remove(int index) {
        if(index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }

        Student studentRemoved = students[index];
        System.arraycopy(students, index + 1, students, index, size - index - 1);
        students[size - 1] = null;
        size--;

        return studentRemoved;
    }

    public boolean isEmpty() { return size == 0; }

    public void clear() {
        students = new Student[10];
        size = 0;
    }

    @Override
    public Spliterator<Student> spliterator() {
        return Arrays.spliterator(students, 0, size);
    }

    public Stream<Student> stream() {
        return StreamSupport.stream(spliterator(), false);
    }

    public Stream<Student> parallelStream() {
        return StreamSupport.stream(spliterator(), true);
    }

    private void checkNull(Student student) {
        if (student == null) {
            throw new NullPointerException("Нельзя добавить null в список студентов!");
        }
    }
}

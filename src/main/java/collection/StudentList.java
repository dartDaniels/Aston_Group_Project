package collection;

import model.Student;

import java.util.*;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public class StudentList implements Iterable<Student> {
    private final static int INCAPACITY = 10;

    private Student[] students = new Student[INCAPACITY];
    private int size = 0;

    private final Set<Integer> recordNums = new HashSet<>();

    public void add(Student student) {
        checkNull(student);

        if (!recordNums.add(student.getRecordBookNum())) {
            throw new IllegalArgumentException("Такой студент уже есть в списке");
        }

        if (size == students.length) {
            students = Arrays.copyOf(students, students.length * 2);
        }
        students[size++] = student;
    }

    public void set(int index, Student student) {
        checkNull(student);
        checkIndex(index, "set");

        if (recordNums.contains(student.getRecordBookNum()) &&
                students[index].getRecordBookNum() != student.getRecordBookNum()) {
            throw new IllegalArgumentException("Такой студент уже есть в списке");
        }
        recordNums.remove(students[index].getRecordBookNum());
        recordNums.add(student.getRecordBookNum());
        students[index] = student;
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
        checkIndex(index, "get");
        return students[index];
    }

    public Student remove(int index) {
        checkIndex(index, "remove");
        Student studentRemoved = students[index];
        System.arraycopy(students, index + 1, students, index, size - index - 1);
        students[size - 1] = null;
        size--;
        recordNums.remove(studentRemoved.getRecordBookNum());
        return studentRemoved;
    }

    public boolean isEmpty() { return size == 0; }

    public void clear() {
        students = new Student[10];
        size = 0;
        recordNums.clear();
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

    private void checkIndex(int index, String methName) {
        if(index < 0 || index >= size) {
            throw new IndexOutOfBoundsException(methName + " за пределами коллекции.");
        }
    }

}

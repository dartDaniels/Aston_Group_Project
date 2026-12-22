package model;

import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;

public class StudentList<Student> implements Iterable<Student> {
    @Override
    public Iterator<Student> iterator() {
        return null;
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

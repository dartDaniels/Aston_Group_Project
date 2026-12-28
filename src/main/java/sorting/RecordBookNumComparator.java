package sorting;

import model.Student;

import java.util.Comparator;

public class RecordBookNumComparator implements Comparator<Student> {
    @Override
    public int compare(Student student1, Student student2) {
        return Integer.compare(student1.getRecordBookNum(), student2.getRecordBookNum());
    }
}

package sorting;

import model.Student;

import java.util.Comparator;

public class GroupIdComparator implements Comparator<Student> {

    @Override
    public int compare(Student student1, Student student2) {
        return student1.getGroupId().compareTo(student2.getGroupId());
    }
}

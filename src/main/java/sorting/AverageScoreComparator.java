package sorting;

import model.Student;

import java.util.Comparator;

public class AverageScoreComparator implements Comparator<Student> {
    @Override
    public int compare(Student student1, Student student2) {
        return Float.compare(student1.getAverageScore(), student2.getAverageScore());
    }
}

import model.StudentBuilder;
import model.Student;
import model.StudentList;

import java.util.concurrent.ThreadLocalRandom;

public class Main {
    public static void main(String[] args) {
        StudentList studentList = new StudentList();

        for (int i = 0; i < 10; i++) {
            float score = ThreadLocalRandom.current().nextFloat() * 4.0f + 1.0f;
            studentList.add(new StudentBuilder()
                    .setGroupId((short) (i + 1))
                    .setAverageScore(score)
                    .setRecordBookNum(1000 + i)
                    .build());
        }

        studentList.forEach(System.out::println);

        System.out.println("size = " + studentList.size());              // 10

        long count = studentList.stream().count();
        System.out.println("stream count = " + count);                // 10

        double sum = studentList.stream()
                .mapToDouble(Student::getAverageScore)
                .sum();
        System.out.println("sum of average scores = " + sum);         // ~30.0 (10 случайных оценок 1..5, среднее ~3.0)

        studentList.parallelStream()
                .filter(s -> s.getAverageScore() > 3.0f)
                .forEach(System.out::println);                        // студенты с оценкой > 3.0 (0..10 строк, случайно)
    }
}

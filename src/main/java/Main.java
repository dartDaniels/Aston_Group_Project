import model.StudentBuilder;
import model.Student;

public class Main {
    public static void main(String[] args) {
        StudentBuilder builder = new StudentBuilder();

        Student student = builder.setGroupId((short) 13)
                .setAverageScore(4.2F)
                .setRecordBookNum(25678)
                .build();

        System.out.println(student);
    }
}

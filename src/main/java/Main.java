import model.StudentBuilder;
import model.Student;
import model.StudentList;

public class Main {
    public static void main(String[] args) {

        StudentList studentList = new StudentList();

        studentList.add(new StudentBuilder()
                .setGroupId((short) 13)
                .setAverageScore(4.2F)
                .setRecordBookNum(25678)
                .build());
        studentList.add(new StudentBuilder()
                .setGroupId((short) 1)
                .setAverageScore((float) 1.0)
                .setRecordBookNum((short) 5)
                .build());
        studentList.add(new StudentBuilder()
                .setGroupId((short) 2)
                .setAverageScore((float) 5)
                .setRecordBookNum((short) 2)
                .build());
        studentList.add(new StudentBuilder()
                .setGroupId((short) 3)
                .setAverageScore((float) 3.5)
                .setRecordBookNum((short) 3)
                .build());

        studentList.forEach(System.out::println);

        System.out.println(studentList.size());
    }
}

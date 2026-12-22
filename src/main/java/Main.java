import model.StudentBuilder;
import model.Student;
import model.StudentList;

public class Main {
    public static void main(String[] args) {
        StudentBuilder builder = new StudentBuilder();

        Student student = builder.setGroupId((short) 13)
                .setAverageScore(4.2F)
                .setRecordBookNum(25678)
                .build();

        Student student1 = builder.setGroupId((short) 1).setAverageScore((float) 1.0).setRecordBookNum((short) 1).build();
        Student student2 = builder.setGroupId((short) 2).setAverageScore((float) 4.0).setRecordBookNum((short) 2).build();
        Student student3 = builder.setGroupId((short) 3).setAverageScore((float) 3.5).setRecordBookNum((short) 3).build();

        StudentList<Student> studentList = new StudentList<Student>();

        studentList.add(student);
        studentList.add(student1);
        studentList.add(student2);
        studentList.add(student3);

        studentList.forEach(System.out::println);

        System.out.println(studentList.size());
    }
}

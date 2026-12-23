import collection.StudentList;
import counting.*;

import org.junit.Test;
import static org.junit.Assert.*;

public class CountingTest {
    @Test
    public void CountingByGroupIdTest() {
        StudentList studentList = ApplicationTestValues.getStudentList1();

        String needElement = "104";

        StudentService studentService = new StudentService(studentList, new CountingByGroupIdStrategy());

        int actual = studentService.printStudentCountElement(needElement);

        assertEquals(4, actual);
    }

    @Test
    public void CountingByGroupIdWithManyStudentsTest() {
        StudentList studentList = ApplicationTestValues.getStudentList2();

        String needElement = "104";

        StudentService studentService = new StudentService(studentList, new CountingByGroupIdStrategy());

        int actual = studentService.printStudentCountElement(needElement);

        assertEquals(72, actual);
    }

    @Test
    public void CountingByAvgScoreTest() {
        StudentList studentList = ApplicationTestValues.getStudentList1();

        String needElement = "4.5";

        StudentService studentService = new StudentService(studentList, new CountingByAvgScoreStrategy());

        int actual = studentService.printStudentCountElement(needElement);

        assertEquals(4, actual);
    }

    @Test
    public void CountingByAvgScoreWithManyStudentsTest() {
        StudentList studentList = ApplicationTestValues.getStudentList3();

        String needElement = "4.5";

        StudentService studentService = new StudentService(studentList, new CountingByAvgScoreStrategy());

        int actual = studentService.printStudentCountElement(needElement);

        assertEquals(113, actual);
    }

    @Test
    public void CountingByRecordBookNumTest() {
        StudentList studentList = ApplicationTestValues.getStudentList1();

        String needElement = "1007";

        StudentService studentService = new StudentService(studentList, new CountingByRecordBookNumStrategy());

        int actual = studentService.printStudentCountElement(needElement);

        assertEquals(1, actual);
    }
}

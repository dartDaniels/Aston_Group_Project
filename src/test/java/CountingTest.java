import collection.StudentList;
import counting.CountingByGroupIdStrategy;
import counting.CountingStrategy;
import counting.StudentService;

import org.junit.Test;
import static org.junit.Assert.*;

public class CountingTest {
    @Test
    public void CountingByAvgTest() {
        StudentList studentList = ApplicationTestValues.getStudentList1();

        String needElement = "104";

        StudentService studentService = new StudentService(studentList, new CountingByGroupIdStrategy());

        int actual = studentService.printStudentCountElement(needElement);

        assertEquals(4, actual);
    }

    @Test
    public void CountingByAvgWithManyStudentsTest() {
        StudentList studentList = ApplicationTestValues.getStudentList2();

        String needElement = "104";

        StudentService studentService = new StudentService(studentList, new CountingByGroupIdStrategy());

        int actual = studentService.printStudentCountElement(needElement);

        assertEquals(72, actual);
    }
}

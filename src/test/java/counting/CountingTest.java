package counting;

import collection.StudentList;

import org.junit.Test;
import static org.junit.Assert.*;

public class CountingTest {

    // Positive tests
    @Test
    public void countingByGroupIdTest() {
        StudentList studentList = ApplicationTestValues.getStudentList1();

        String needElement = "ИБ-104";

        StudentService studentService = new StudentService(studentList, new CountingByGroupIdStrategy());

        int actual = studentService.printStudentCountElement(needElement);

        assertEquals(4, actual);
    }

    @Test
    public void countingByGroupIdWithManyStudentsTest() {
        StudentList studentList = ApplicationTestValues.getStudentList2();

        String needElement = "ИЖ-104";

        StudentService studentService = new StudentService(studentList, new CountingByGroupIdStrategy());

        int actual = studentService.printStudentCountElement(needElement);

        assertEquals(72, actual);
    }

    @Test
    public void countingByAvgScoreTest() {
        StudentList studentList = ApplicationTestValues.getStudentList1();

        String needElement = "4.5";

        StudentService studentService = new StudentService(studentList, new CountingByAvgScoreStrategy());

        int actual = studentService.printStudentCountElement(needElement);

        assertEquals(4, actual);
    }

    @Test
    public void countingByAvgScoreWithManyStudentsTest() {
        StudentList studentList = ApplicationTestValues.getStudentList3();

        String needElement = "4.5";

        StudentService studentService = new StudentService(studentList, new CountingByAvgScoreStrategy());

        int actual = studentService.printStudentCountElement(needElement);

        assertEquals(113, actual);
    }

    @Test
    public void countingByRecordBookNumTest() {
        StudentList studentList = ApplicationTestValues.getStudentList1();

        String needElement = "1007";

        StudentService studentService = new StudentService(studentList, new CountingByRecordBookNumStrategy());

        int actual = studentService.printStudentCountElement(needElement);

        assertEquals(1, actual);
    }

    @Test
    public void zeroCountingTest() {
        StudentList studentList = ApplicationTestValues.getStudentList1();

        String needElement = "1";

        StudentService studentService = new StudentService(studentList, new CountingByRecordBookNumStrategy());

        int actual = studentService.printStudentCountElement(needElement);

        assertEquals(0, actual);
    }

    // Negative tests
    @Test
    public void studentServiceIllegalStrudenListTest() {
        StudentList studentList = null;

        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> new StudentService(studentList, new CountingByRecordBookNumStrategy()));

        assertEquals("Список студентов не должен быть пустым", exception.getMessage());
    }

    @Test
    public void studentServiceEmptyListTest() {
        StudentList studentList = new StudentList();

        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> new StudentService(studentList, new CountingByRecordBookNumStrategy()));

        assertEquals("Список студентов не должен быть пустым", exception.getMessage());
    }

    @Test
    public void studentServiceIllegalCountingStrategyTest() {
        StudentList studentList = ApplicationTestValues.getStudentList1();

        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> new StudentService(studentList, null));

        assertEquals("Не выбрано поле поиска", exception.getMessage());
    }

    @Test
    public void studentServiceIllegalElementTest() {
        StudentList studentList = ApplicationTestValues.getStudentList1();

        String element = null;

        StudentService studentService = new StudentService(studentList, new CountingByRecordBookNumStrategy());

        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> studentService.printStudentCountElement(element));

        assertEquals("Элемент не должен быть null или пустым", exception.getMessage());
    }

    @Test
    public void studentServiceEmptyElementTest() {
        StudentList studentList = ApplicationTestValues.getStudentList1();

        String element = "";

        StudentService studentService = new StudentService(studentList, new CountingByRecordBookNumStrategy());

        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> studentService.printStudentCountElement(element));

        assertEquals("Элемент не должен быть null или пустым", exception.getMessage());
    }
}

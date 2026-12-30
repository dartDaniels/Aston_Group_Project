package model;

import org.junit.Test;

import static org.junit.Assert.*;

public class StudentTest {

    // Positive tests

    @Test
    public void createValidStudentTest() {
        Student student = Student.builder()
                .groupId("ИС-1007")
                .averageScore(4.5f)
                .recordBookNum(12345)
                .build();

        assertEquals("ИС-1007", student.getGroupId());
        assertEquals(4.5f, student.getAverageScore(), 0f);
        assertEquals(12345, student.getRecordBookNum());
    }

    @Test
    public void roundAverageScoreStudentTest() {
        Student student = Student.builder()
                .groupId("ИС-1007")
                .averageScore(4.4999f)
                .recordBookNum(12345)
                .build();

        assertEquals("ИС-1007", student.getGroupId());
        assertEquals(4.5f, student.getAverageScore(), 0.001f);
        assertEquals(12345, student.getRecordBookNum());
    }

    @Test
    public void createStudentWithBoundaryValuesTest() {
        Student minStudent = Student.builder()
                .groupId("ИС-21")
                .averageScore(Student.MINAVERAGESCORE)
                .recordBookNum(1)
                .build();
        assertNotNull(minStudent);

        Student maxStudent = Student.builder()
                .groupId("АБВГ-12345")
                .averageScore(Student.MAXAVERAGESCORE)
                .recordBookNum(Integer.MAX_VALUE)
                .build();
        assertNotNull(maxStudent);
    }

    @Test
    public void beEqualWhenAllFieldsAreSameTest() {
        Student s1 = Student.builder()
                .groupId("ИС-104")
                .averageScore(4.52f)
                .recordBookNum(777)
                .build();

        Student s2 = Student.builder()
                .groupId("ИС-104")
                .averageScore(4.49f)
                .recordBookNum(777)
                .build();

        assertEquals(s1, s2);
        assertEquals(s1.hashCode(), s2.hashCode());
    }

    @Test
    public void notBeEqualWhenRecordBookNumIsSameButOtherFieldsDifferTest() {
        Student s1 = Student.builder()
                .groupId("ИС-104")
                .averageScore(3.2f)
                .recordBookNum(777)
                .build();

        Student s2 = Student.builder()
                .groupId("ИС-105")
                .averageScore(4.9f)
                .recordBookNum(777)
                .build();

        assertNotEquals(s1, s2);
        assertNotEquals(s1.hashCode(), s2.hashCode());
    }

    @Test
    public void formatToStringProperlyTest() {
        Student student = Student.builder()
                .groupId("ИС-202")
                .averageScore(4.3f)
                .recordBookNum(42)
                .build();

        assertEquals("Студент: группа = ИС-202, средний балл = 4.3, номер зачётной книжки = 42",
                student.toString());
    }

    // Negative tests

    @Test
    public void throwWhenGroupIdIsNullTest() {
        Student.Builder builder = Student.builder()
                .groupId(null)
                .averageScore(4.0f)
                .recordBookNum(100);

        RuntimeException ex = assertThrows(RuntimeException.class, builder::build);
        assertTrue(ex.getMessage().contains("Строка отсутствует (null)"));
    }

    @Test
    public void throwWhenGroupIdIsEmptyTest() {
        Student.Builder builder = Student.builder()
                .groupId("")
                .averageScore(4.0f)
                .recordBookNum(100);

        RuntimeException ex = assertThrows(RuntimeException.class, builder::build);
        assertTrue(ex.getMessage().contains("Строка пустая"));
    }

    @Test
    public void throwWhenGroupIdTooShortTest() {
        String[] shortGroups = {"А-1", "ИС-1", "1234"};

        for (String group : shortGroups) {
            Student.Builder builder = Student.builder()
                    .groupId(group)
                    .averageScore(4.0f)
                    .recordBookNum(100);

            RuntimeException ex = assertThrows(
                    "Ожидалось исключение для группы: " + group,
                    RuntimeException.class,
                    builder::build
            );
            assertTrue(ex.getMessage().contains("Длина меньше 5 символов"));
        }
    }

    @Test
    public void throwWhenGroupIdTooLongTest() {
        String[] longGroups = {"12345678901", "АБВГД-12345", "АБВГ-123456"};

        for (String group : longGroups) {
            Student.Builder builder = Student.builder()
                    .groupId(group)
                    .averageScore(4.0f)
                    .recordBookNum(100);

            RuntimeException ex = assertThrows(
                    "Ожидалось исключение для группы: " + group,
                    RuntimeException.class,
                    builder::build
            );
            assertTrue(ex.getMessage().contains("Длина больше 10 символов"));
        }
    }

    @Test
    public void throwWhenGroupIdInvalidFormatTest() {
        String[] invalidGroups = {"IS-107", "ИС107", "ИС-1А", "А-1234", "АБВГД-12", "АБ-123456", "202M-"};

        for (String group : invalidGroups) {
            Student.Builder builder = Student.builder()
                    .groupId(group)
                    .averageScore(4.0f)
                    .recordBookNum(100);

            RuntimeException ex = assertThrows(
                    "Ожидалось исключение для группы: " + group,
                    RuntimeException.class,
                    builder::build
            );
            assertTrue(ex.getMessage().contains("Не соответствует формату"));
        }
    }

    @Test
    public void throwWhenAverageScoreOutOfRangeTest() {
        float[] invalidScores = {0.99f, 0.0f, -2.5f, 5.01f, 10.0f};

        for (float invalidScore : invalidScores) {
            Student.Builder builder = Student.builder()
                    .groupId("ИС-407")
                    .averageScore(invalidScore)
                    .recordBookNum(100);

            assertThrows(
                    "Ожидалось исключение для балла: " + invalidScore,
                    RuntimeException.class,
                    builder::build
            );
        }
    }

    @Test
    public void throwWhenAverageScoreIsNaNOrInfiniteTest() {
        float[] specialScores = {Float.NaN, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY};

        for (float score : specialScores) {
            Student.Builder builder = Student.builder()
                    .groupId("ИС-407")
                    .averageScore(score)
                    .recordBookNum(100);

            assertThrows(
                    "Ожидалось исключение для балла: " + score,
                    RuntimeException.class,
                    builder::build
            );
        }
    }

    @Test
    public void throwWhenRecordBookNumNotPositiveTest() {
        int[] invalidNums = {0, -1, -100, Integer.MIN_VALUE};

        for (int num : invalidNums) {
            Student.Builder builder = Student.builder()
                    .groupId("ИС-407")
                    .averageScore(4.0f)
                    .recordBookNum(num);

            RuntimeException ex = assertThrows(
                    "Ожидалось исключение для номера зачётки: " + num,
                    RuntimeException.class,
                    builder::build
            );
            assertTrue(ex.getMessage().contains("строго больше нуля"));
        }
    }
}
package model;

import org.junit.Test;

import static org.junit.Assert.*;

public class StudentTest {

    // Positive tests
    @Test
    public void createValidStudentTest() {
        Student student = Student.builder()
                .groupId("1007")
                .averageScore(4.5f)
                .recordBookNum(12345)
                .build();

        assertEquals("1007", student.getGroupId());
        assertEquals(4.5f, student.getAverageScore(), 0f);
        assertEquals(12345, student.getRecordBookNum());
    }

    @Test
    public void roundAverageScoreStudentTest() {
        Student student = Student.builder()
                .groupId("1007")
                .averageScore(4.4999f)
                .recordBookNum(12345)
                .build();

        assertEquals("1007", student.getGroupId());
        assertEquals(4.5f, student.getAverageScore(), 0.001f);
        assertEquals(12345, student.getRecordBookNum());
    }

    @Test
    public void createStudentWithBoundaryValuesTest() {
        Student minStudent = Student.builder()
                .groupId("1234567890")
                .averageScore(1f)
                .recordBookNum(1)
                .build();
        assertNotNull(minStudent);

        Student maxStudent = Student.builder()
                .groupId("")
                .averageScore(5f)
                .recordBookNum(Integer.MAX_VALUE)
                .build();
        assertNotNull(maxStudent);
    }

    // Negative tests
    @Test
    public void shouldThrowWhenGroupIdTooLongTest() {
        Student.Builder builder = Student.builder()
                .groupId("12345678901")
                .averageScore(4.0f)
                .recordBookNum(100);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, builder::build);
        assertTrue(ex.getMessage().contains("Недопустимое ИД группы"));
    }

    @Test
    public void shouldThrowWhenGroupIdIsNullTest() {
        Student.Builder builder = Student.builder()
                .groupId(null)
                .averageScore(4.0f)
                .recordBookNum(100);

        assertThrows(NullPointerException.class, builder::build);
    }

    @Test
    public void shouldThrowWhenAverageScoreOutOfRangeTest() {
        float[] invalidScores = {0.99f, 0.0f, -2.5f, 5.01f, 10.0f};

        int i = 0;
        for (float invalidScore : invalidScores) {
            Student.Builder builder = Student.builder()
                    .groupId("407")
                    .averageScore(invalidScore)
                    .recordBookNum(100 );

            assertThrows(
                    "Ожидалось исключение для балла: " + invalidScore,
                    IllegalArgumentException.class,
                    builder::build
            );
        }
    }

    @Test
    public void shouldBeEqualWhenRecordBookNumIsSame() {
        Student s1 = Student.builder()
                .groupId("104")
                .averageScore(3.2f)
                .recordBookNum(777)
                .build();

        Student s2 = Student.builder()
                .groupId("105")
                .averageScore(4.9f)
                .recordBookNum(777)
                .build();

        assertEquals(false, s1.equals(s2));
        assertEquals(false, s1.hashCode() == s2.hashCode());
    }

    @Test
    public void shouldFormatToStringProperly() {
        Student student = Student.builder()
                .groupId("202M")
                .averageScore(4.3f)
                .recordBookNum(42)
                .build();

        assertEquals("Студент: группа = 202M, средний балл = 4.3, номер зачетной книжки = 42",
                student.toString());
    }
}

package collection;

import model.Student;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

import static org.junit.Assert.*;

public class StudentListTest {
    private StudentList list;

    @Before
    public void setUp() {
        list = new StudentList();
    }

    private Student createStudent(String groupId, float score, int recordBookNum) {
        return Student.builder()
                .groupId(groupId)
                .averageScore(score)
                .recordBookNum(recordBookNum)
                .build();
    }

    // Positive tests

    @Test
    public void beEmptyInitiallyTest() {
        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    public void addAndGetStudentsTest() {
        Student s1 = createStudent("ИС-107", 4.5f, 101);
        Student s2 = createStudent("ИС-107", 3.8f, 102);

        list.add(s1);
        list.add(s2);

        assertFalse(list.isEmpty());
        assertEquals(2, list.size());
        assertEquals(s1, list.get(0));
        assertEquals(s2, list.get(1));
    }

    @Test
    public void growInternalArrayBeyondInitialCapacityTest() {
        int count = 25;
        for (int i = 1; i <= count; i++) {
            list.add(createStudent(i > 9 ? "ИС-1" + i : "ИС-10" + i, 4.0f, i));
        }

        assertEquals(count, list.size());
        assertEquals(1, list.get(0).getRecordBookNum());
        assertEquals(count, list.get(count - 1).getRecordBookNum());
    }

    @Test
    public void setNewStudentWithSameRecordBookNumTest() {
        list.add(createStudent("ИС-107", 3.5f, 101));
        Student updated = createStudent("ИС-108", 4.8f, 101);

        list.set(0, updated);

        assertEquals(1, list.size());
        assertEquals("ИС-108", list.get(0).getGroupId());
        assertEquals(4.8f, list.get(0).getAverageScore(), 0.001f);
        assertEquals(101, list.get(0).getRecordBookNum());
    }

    @Test
    public void setStudentWithNewUniqueRecordBookNumAndFreeOldOneTest() {
        list.add(createStudent("ИС-107", 4.0f, 101));
        Student replacement = createStudent("ИС-108", 4.5f, 202);

        list.set(0, replacement);
        assertEquals(202, list.get(0).getRecordBookNum());

        list.add(createStudent("ИС-109", 3.9f, 101));
        assertEquals(2, list.size());
    }

    @Test
    public void removeElementAndShiftRemainingTest() {
        Student s1 = createStudent("ИС-107", 4.0f, 1);
        Student s2 = createStudent("ПМ-207", 4.1f, 2);
        Student s3 = createStudent("АБ-307", 4.2f, 3);
        list.add(s1);
        list.add(s2);
        list.add(s3);

        Student removed = list.remove(1);

        assertEquals(s2, removed);
        assertEquals(2, list.size());
        assertEquals(s1, list.get(0));
        assertEquals(s3, list.get(1));
    }

    @Test
    public void reAddingRecordBookNumAfterRemoveTest() {
        Student s1 = createStudent("ИС-107", 4.0f, 101);
        list.add(s1);

        list.remove(0);
        assertTrue(list.isEmpty());

        list.add(s1);
        assertEquals(1, list.size());
    }

    @Test
    public void clearListAndRecordNumsTest() {
        Student s1 = createStudent("ИС-107", 4.0f, 1);
        Student s2 = createStudent("ИС-108", 4.5f, 2);
        list.add(s1);
        list.add(s2);

        list.clear();

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());

        list.add(s1);
        assertEquals(1, list.size());
    }

    @Test
    public void iterateOverElementsInOrderTest() {
        Student s1 = createStudent("ИС-107", 4.0f, 1);
        Student s2 = createStudent("ИС-108", 4.5f, 2);
        list.add(s1);
        list.add(s2);

        List<Student> iterated = new ArrayList<>();
        for (Student s : list) {
            iterated.add(s);
        }

        assertEquals(2, iterated.size());
        assertEquals(s1, iterated.get(0));
        assertEquals(s2, iterated.get(1));
    }

    @Test
    public void supportStreamAndParallelStreamTest() {
        for (int i = 1; i <= 5; i++) {
            list.add(createStudent("ИС-10" + i, 3.0f + i * 0.4f, i));
        }

        List<Integer> fromStream = list.stream()
                .map(Student::getRecordBookNum)
                .collect(Collectors.toList());
        assertEquals(5, fromStream.size());
        assertEquals(Integer.valueOf(1), fromStream.get(0));
        assertEquals(Integer.valueOf(5), fromStream.get(4));

        long parallelCount = list.parallelStream()
                .filter(s -> s.getAverageScore() >= 4.0f)
                .count();
        assertEquals(3L, parallelCount);
    }

    // Negative tests

    @Test
    public void throwWhenAddingNullTest() {
        assertThrows(NullPointerException.class, () -> list.add(null));
    }

    @Test
    public void throwWhenAddingDuplicateRecordBookNumTest() {
        list.add(createStudent("ИС-107", 4.0f, 100));
        Student duplicate = createStudent("ИС-109", 5.0f, 100);

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> list.add(duplicate)
        );
        assertTrue(ex.getMessage().contains("Такой студент уже есть"));
        assertEquals(1, list.size());
    }

    @Test
    public void throwWhenSettingDuplicateFromAnotherIndexTest() {
        list.add(createStudent("ИС-107", 4.0f, 101));
        list.add(createStudent("ИС-108", 4.5f, 102));

        Student conflict = createStudent("ИС-109", 3.0f, 102);

        assertThrows(IllegalArgumentException.class, () -> list.set(0, conflict));
        assertEquals(101, list.get(0).getRecordBookNum());
    }

    @Test
    public void throwWhenSetWithNullOrInvalidIndexTest() {
        list.add(createStudent("ИС-107", 4.0f, 101));
        Student valid = createStudent("ИС-108", 4.5f, 102);

        assertThrows(NullPointerException.class, () -> list.set(0, null));
        assertThrows(IndexOutOfBoundsException.class, () -> list.set(-1, valid));
        assertThrows(IndexOutOfBoundsException.class, () -> list.set(1, valid));
    }

    @Test
    public void throwWhenGetWithInvalidIndexTest() {
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(0));

        list.add(createStudent("ИС-107", 4.0f, 101));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(1));
    }

    @Test
    public void throwWhenRemoveWithInvalidIndexTest() {
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(0));

        list.add(createStudent("ИС-107", 4.0f, 1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(1));
    }

    @Test
    public void throwNoSuchElementWhenIteratorExhaustedTest() {
        Iterator<Student> it = list.iterator();
        assertFalse(it.hasNext());
        assertThrows(NoSuchElementException.class, it::next);
    }

    @Test
    public void throwWhenAddingStudentWithInvalidGroupIdTest() {
        String[] invalidGroups = {
                null,
                "",
                "А-1",
                "ИС-1",
                "АБВГД-12345",
                "АБ-123456",
                "IS-107",
                "ИС107",
                "ИС-1А"
        };

        for (String group : invalidGroups) {
            assertThrows(
                    "Ожидалось исключение для группы: " + group,
                    RuntimeException.class,
                    () -> list.add(createStudent(group, 4.0f, 101))
            );
        }
        assertTrue(list.isEmpty());
    }

    @Test
    public void throwWhenAddingStudentWithInvalidAverageScoreTest() {
        float[] invalidScores = {
                Float.NaN,
                Float.POSITIVE_INFINITY,
                Float.NEGATIVE_INFINITY,
                0.99f,
                0.0f,
                -2.5f,
                5.01f,
                6.0f
        };

        for (float score : invalidScores) {
            assertThrows(
                    "Ожидалось исключение для балла: " + score,
                    RuntimeException.class,
                    () -> list.add(createStudent("ИС-107", score, 101))
            );
        }
        assertTrue(list.isEmpty());
    }

    @Test
    public void throwWhenAddingStudentWithInvalidRecordBookNumTest() {
        int[] invalidNums = {0, -1, -100, Integer.MIN_VALUE};

        for (int num : invalidNums) {
            assertThrows(
                    "Ожидалось исключение для номера зачётки: " + num,
                    RuntimeException.class,
                    () -> list.add(createStudent("ИС-107", 4.0f, num))
            );
        }
        assertTrue(list.isEmpty());
    }
}
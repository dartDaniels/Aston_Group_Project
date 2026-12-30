package io;

import collection.StudentList;
import model.Student;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

import static org.junit.Assert.*;

public class InputOutputTest {

    private static final Path INPUT_FILE = Path.of("src/main/resources/input_file.txt");
    private static final Path RESULTS_FILE = Path.of("src/main/resources/results.log");

    private byte[] inputBackup;
    private boolean inputExisted;

    private byte[] resultsBackup;
    private boolean resultsExisted;

    @Before
    public void backupFiles() throws IOException {
        inputExisted = Files.exists(INPUT_FILE);
        if (inputExisted) {
            inputBackup = Files.readAllBytes(INPUT_FILE);
        }

        resultsExisted = Files.exists(RESULTS_FILE);
        if (resultsExisted) {
            resultsBackup = Files.readAllBytes(RESULTS_FILE);
        }
    }

    @After
    public void restoreFiles() throws IOException {
        if (inputExisted) {
            Files.write(INPUT_FILE, inputBackup);
        } else {
            Files.deleteIfExists(INPUT_FILE);
        }

        if (resultsExisted) {
            Files.write(RESULTS_FILE, resultsBackup);
        } else {
            Files.deleteIfExists(RESULTS_FILE);
        }
    }

    @Test
    public void fakeDataGeneratorZeroSizeTest() throws IOException {
        StudentList list = FakeDataGenerator.getRandomStudents(0);
        assertNotNull(list);
        assertFalse(list.iterator().hasNext());
    }

    @Test
    public void fakeDataGeneratorGeneratesValidStudentsTest() throws IOException {
        int size = 10;
        StudentList list = FakeDataGenerator.getRandomStudents(size);

        int count = 0;
        for (Student student : list) {
            assertNotNull(student);
            assertNotNull(student.getGroupId());
            assertTrue(student.getAverageScore() >= Student.MINAVERAGESCORE);
            assertTrue(student.getAverageScore() <= Student.MAXAVERAGESCORE);
            assertTrue(student.getRecordBookNum() >= 1);
            count++;
        }
        assertEquals(size, count);
    }

    @Test
    public void groupIdGeneratorFormatTest() {
        FakeDataGenerator.CustomFakeDataProvider faker = new FakeDataGenerator.CustomFakeDataProvider();
        String groupId = faker.groupIdGenerator().nextGroupId();

        assertNotNull(groupId);
        assertTrue(groupId.matches("[А-ЯЁ]{2,4}-\\d{2,5}"));
    }

    @Test
    public void inputManualDataValidInputTest() throws IOException {
        String simulatedInput = String.join("\n",
                "ИБ-104", "4.5", "1001",
                "КТ-202", "3.8", "1002"
        ) + "\n";

        StudentList list = InputManualData.getStudentsFromConsole(2, new Scanner(simulatedInput));

        int count = 0;
        for (Student ignored : list) {
            count++;
        }
        assertEquals(2, count);
    }

    @Test
    public void inputManualDataRetriesOnInvalidInputTest() throws IOException {
        String simulatedInput = String.join("\n",
                "   ",
                "ИБ-104",
                "не_число",
                "4.2",
                "1005"
        ) + "\n";

        StudentList list = InputManualData.getStudentsFromConsole(1, new Scanner(simulatedInput));

        Student first = list.iterator().next();
        assertEquals("ИБ-104", first.getGroupId());
        assertEquals(4.2f, first.getAverageScore(), 0.001f);
        assertEquals(1005, first.getRecordBookNum());
    }

    @Test
    public void inputFileReaderReadsValidAndSkipsInvalidLinesTest() throws IOException {
        String content = String.join("\n",
                "ИБ-104; 4.5; 1001",
                "битая_строка_без_разделителей",
                "КТ-202; 3.9; 1002"
        ) + "\n";
        Files.writeString(INPUT_FILE, content, StandardCharsets.UTF_8);

        StudentList list = InputFileReader.getStudentsFromFile();

        int count = 0;
        for (Student ignored : list) {
            count++;
        }
        assertEquals(2, count);
    }

    @Test
    public void inputFileReaderEmptyFileTest() throws IOException {
        Files.writeString(INPUT_FILE, "", StandardCharsets.UTF_8);

        StudentList list = InputFileReader.getStudentsFromFile();
        assertNotNull(list);
        assertFalse(list.iterator().hasNext());
    }

    @Test
    public void resultFileWriterAppendsHeaderAndItemsTest() throws IOException {
        Files.deleteIfExists(RESULTS_FILE);

        ResultFileWriter writer = new ResultFileWriter();
        writer.append("Тестовая выгрузка", List.of("Студент 1", "Студент 2"));

        assertTrue(Files.exists(RESULTS_FILE));
        String content = Files.readString(RESULTS_FILE, StandardCharsets.UTF_8);
        assertTrue(content.contains("=== Тестовая выгрузка ==="));
        assertTrue(content.contains("Студент 1"));
        assertTrue(content.contains("Студент 2"));
        assertTrue(content.contains("Размер: 2"));
    }

    @Test
    public void resultFileWriterNullCollectionDoesNotCreateFileTest() throws IOException {
        Files.deleteIfExists(RESULTS_FILE);

        ResultFileWriter writer = new ResultFileWriter();
        writer.append("Пустой тест", null);

        assertFalse(Files.exists(RESULTS_FILE));
    }
}
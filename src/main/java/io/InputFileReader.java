package io;

import collection.StudentList;
import logger.AppLogger;
import model.Student;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

public class InputFileReader {
    private static final String WS_CLASS =
            "\\s\\u00A0\\u1680\\u2000-\\u200A\\u2028\\u2029\\u202F\\u205F\\u3000";
    private static final Path FILE_PATH = Path.of("src/main/resources/input_file.txt");

    public static StudentList getStudentsFromFile() throws IOException {
        int indx = 0;
        List<String> inputArray = Files.readAllLines(FILE_PATH, StandardCharsets.UTF_8);
        StudentList studentList = new StudentList();

        // TODO
        // сделать заполнение коллекции через стрим

        for (String s : inputArray) {
            String[] stLine = s.split("; ");
            String groupId = normalizeGroupId(stLine[0]);
            float averageScore = parseAvgScore(stLine[1]);
            int recordBookNum = parseRecordBookNum(stLine[2]);

            studentList.add(Student.builder()
                    .groupId(groupId)
                    .averageScore(averageScore)
                    .recordBookNum(recordBookNum)
                    .build());
            indx++;
        }

        System.out.println("Обработано записей: " + indx);
        return studentList;
    }

    private static String normalizeGroupId(String input) {
        if (input == null) {
            return null;
        }

        String s = input;
        s = s.replace("\u200B", "")
                .replace("\u200C", "")
                .replace("\u200D", "")
                .replace("\uFEFF", "")
                .replace("\u00AD", "");

        s = s.replace('\u2010', '-')
                .replace('\u2011', '-')
                .replace('\u2012', '-')
                .replace('\u2013', '-')
                .replace('\u2014', '-')
                .replace('\u2015', '-')
                .replace('\u2212', '-')
                .replace('\u2043', '-');

        s = java.text.Normalizer.normalize(s, java.text.Normalizer.Form.NFC);
        s = trimUnicodeWhitespace(s);
        s = collapseWhitespace(s);
        s = s.toUpperCase(Locale.ROOT);

        return s;
    }

    private static String trimUnicodeWhitespace(String s) {
        s = s.replaceAll("^[" + WS_CLASS + "]+", "");
        s = s.replaceAll("[" + WS_CLASS + "]+$", "");
        return s;
    }

    private static String collapseWhitespace(String s) {
        return s.replaceAll("[" + WS_CLASS + "]+", " ");
    }

    private static float parseAvgScore(String input) {
        try {
            if (input == null) {
                throw new ValidationException("Строка отсутствует (null): ", null);
            }
            if (input.trim().isEmpty()) {
                throw new ValidationException("Строка пустая или состоит только из пробелов: ", input);
            }

            float value;
            try {
                value = Float.parseFloat(input);
            } catch (NumberFormatException e) {
                throw new ValidationException("Строка не является числом: ", input);
            }

            return value;

        } catch (ValidationException e) {
            AppLogger.logError(e.getMessage(), e);
            return 0.0f;
        }
    }

    private static int parseRecordBookNum(String input) {
        try {
            if (input == null) {
                throw new ValidationException("Строка отсутствует (null): ", null);
            }
            if (input.trim().isEmpty()) {
                throw new ValidationException("Строка пустая или состоит только из пробелов: ", input);
            }

            int value;
            try {
                value = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                throw new ValidationException("Строка не является целым числом: ", input);
            }

            return value;

        } catch (ValidationException e) {
            AppLogger.logError(e.getMessage(), e);
            return 0;
        }
    }

    private static class ValidationException extends RuntimeException {
        private final String failedString;

        ValidationException(String message, String failedString) {
            super(message);
            this.failedString = failedString;
        }

        String getFailedString() {
            return failedString;
        }
    }
}

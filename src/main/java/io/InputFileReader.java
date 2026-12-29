package io;

import collection.StudentList;
import logger.AppLogger;
import model.Student;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

public class InputFileReader {
    private static final String WS_CLASS =
            "\\s\\u00A0\\u1680\\u2000-\\u200A\\u2028\\u2029\\u202F\\u205F\\u3000";
    private static final Path FILE_PATH = Path.of("src/main/resources/input_file.txt");

    public static StudentList getStudentsFromFile() throws IOException {
        List<String> lines = Files.readAllLines(FILE_PATH);

        // дополнительное задание 3
        return lines.stream()
                .map(InputFileReader::parseLine)
                .flatMap(Optional::stream)
                .map(InputFileReader::buildStudent)
                .flatMap(Optional::stream)
                .collect(
                        StudentList::new,
                        (list, student) -> {
                            try {
                                list.add(student);
                            } catch (IllegalArgumentException e) {
                                AppLogger.logError(e.getMessage(), e);
                            }
                        },
                        (list1, list2) -> {
                            for (Student s : list2) {
                                try {
                                    list1.add(s);
                                } catch (IllegalArgumentException e) {
                                    AppLogger.logError(e.getMessage(), e);
                                }
                            }
                        }
                );
    }

private static class RawRecord {
    final String groupId;
    final float avgScore;
    final int recordBookNum;

    RawRecord(String groupId, float avgScore, int recordBookNum) {
        this.groupId = groupId;
        this.avgScore = avgScore;
        this.recordBookNum = recordBookNum;
    }
}

private static Optional<RawRecord> parseLine(String line) {
    try {
        String[] parts = line.split("; ");

        Optional<String> groupId = normalizeGroupId(parts[0]);
        if (groupId.isEmpty()) {
            return Optional.empty();
        }

        Optional<Float> avgScore = parseAvgScore(parts[1]);
        if (avgScore.isEmpty()) {
            return Optional.empty();
        }

        Optional<Integer> recordBookNum = parseRecordBookNum(parts[2]);
        return recordBookNum.map(integer -> new RawRecord(
                groupId.get(),
                avgScore.get(),
                integer
        ));

    } catch (ArrayIndexOutOfBoundsException e) {
        AppLogger.logError("Строка не содержит трёх частей: ", e);
        return Optional.empty();
    }
}

    private static Optional<Student> buildStudent(RawRecord raw) {
        try {
            return Optional.of(new Student.Builder()
                    .groupId(raw.groupId)
                    .averageScore(raw.avgScore)
                    .recordBookNum(raw.recordBookNum)
                    .build());
        } catch (Exception e) {
            AppLogger.logError(e.getMessage(), e);
            return Optional.empty();
        }
    }

    private static Optional<String> normalizeGroupId(String input) {
        if (input == null) {
            return Optional.empty();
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

        return Optional.of(s);
    }

    private static String trimUnicodeWhitespace(String s) {
        s = s.replaceAll("^[" + WS_CLASS + "]+", "");
        s = s.replaceAll("[" + WS_CLASS + "]+$", "");
        return s;
    }

    private static String collapseWhitespace(String s) {
        return s.replaceAll("[" + WS_CLASS + "]+", " ");
    }

    private static Optional<Float> parseAvgScore(String input) {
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

            return Optional.of(value);

        } catch (ValidationException e) {
            AppLogger.logError(e.getMessage(), e);
            return Optional.empty();
        }
    }

    private static Optional<Integer> parseRecordBookNum(String input) {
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

            return Optional.of(value);

        } catch (ValidationException e) {
            AppLogger.logError(e.getMessage(), e);
            return Optional.empty();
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

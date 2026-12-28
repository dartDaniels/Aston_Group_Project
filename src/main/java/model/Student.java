package model;

import logger.AppLogger;

import java.util.Objects;
import java.util.regex.Pattern;

public final class Student {
    public static final float MINAVERAGESCORE = 1.0f;
    public static final float MAXAVERAGESCORE = 5.0f;
    private static final Pattern GROUP_ID_FORMAT = Pattern.compile("^[А-Яа-яЁё]{2,4}-[0-9]{2,5}$");

    private final String groupId;
    private final float averageScore;
    private final int recordBookNum;

    private Student(Builder builder) {
        try {
            if (checkFields(builder)) {
                this.groupId = builder.groupId;
                this.averageScore = Math.round(builder.averageScore * 10f) / 10f;
                this.recordBookNum = builder.recordBookNum;
            } else {
                throw new ValidationException(
                        "студент не создан: ", builder().groupId
                        + " " + builder().averageScore
                        + " " + builder().recordBookNum);
            }
        } catch (ValidationException e) {
            AppLogger.logError(e.getMessage(), e);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Float.compare(averageScore, student.averageScore) == 0
                && recordBookNum == student.recordBookNum
                && Objects.equals(groupId, student.groupId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(groupId, averageScore, recordBookNum);
    }

    @Override
    public String toString() {
        return "Студент: " +
                "группа = " + getGroupId() +
                ", средний балл = " + getAverageScore() +
                ", номер зачётной книжки = " + getRecordBookNum()
                ;
    }

    public String getGroupId() {
        return groupId;
    }

    public float getAverageScore() {
        return averageScore;
    }

    public int getRecordBookNum() {
        return recordBookNum;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private String groupId;
        private float averageScore;
        private int recordBookNum;

        public Builder() {
        }

        public Builder groupId(String groupId) {
            this.groupId = groupId;
            return this;
        }

        public Builder averageScore(float averageScore) {
            this.averageScore = averageScore;
            return this;
        }

        public Builder recordBookNum(int recordBookNum) {
            this.recordBookNum = recordBookNum;
            return this;
        }

        public Student build() {
            return new Student(this);
        }
    }

    private boolean checkFields(Builder builder) {
        if (validateGroupId(builder.groupId)
                && validateAvgScore(builder.averageScore)
                && validateRecordBookNum(builder.recordBookNum)) {
            return true;
        } else
            return false;
    }

    private static boolean validateGroupId(String input) {
        boolean answer = false;
        try {
            if (input == null) {
                throw new ValidationException("Строка отсутствует (null): ", null);
            }
            if (input.isEmpty()) {
                throw new ValidationException("Строка пустая: ", input);
            }

            int len = input.length();
            if (len < 5) {
                throw new ValidationException(
                        "Длина меньше 5 символов: ", input);
            }
            if (len > 10) {
                throw new ValidationException(
                        "Длина больше 10 символов: ", input);
            }

            if (!GROUP_ID_FORMAT.matcher(input).matches()) {
                throw new ValidationException(
                        "Не соответствует формату «буквы-дефис-цифры»: ", input);
            } else
                answer = true;

        } catch (ValidationException e) {
            AppLogger.logError(e.getMessage(), e);
        }
        return answer;
    }

    private static boolean validateAvgScore(float input) {
        boolean answer = false;
        try {
            if (Float.isNaN(input)) {
                throw new ValidationException(
                        "Значение не является числом (NaN): ", Float.toString(input));
            }
            if (Float.isInfinite(input)) {
                throw new ValidationException(
                        "Значение бесконечно (переполнение): ", Float.toString(input));
            }
            if (input < MINAVERAGESCORE) {
                throw new ValidationException(
                        "Средний балл ниже минимального: ", Float.toString(input));
            }
            if (input > MAXAVERAGESCORE) {
                throw new ValidationException(
                        "Средний балл выше максимального: ", Float.toString(input));
            } else
                answer = true;

        } catch (ValidationException e) {
            AppLogger.logError(e.getMessage(), e);
        }
        return answer;
    }

    private static boolean validateRecordBookNum(int input) {
        boolean answer = false;
        try {
            if (input <= 0) {
                throw new ValidationException(
                        "Значение должно быть строго больше нуля: ", Integer.toString(input));
            } else
                answer = true;

        } catch (ValidationException e) {
            AppLogger.logError(e.getMessage(), e);
        }
        return answer;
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

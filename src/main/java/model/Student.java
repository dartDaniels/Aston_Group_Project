package model;

import java.util.Objects;

public final class Student {
    public static final float MINAVERAGESCORE = 1.0f;
    public static final float MAXAVERAGESCORE = 5.0f;

    private final String groupId;
    private final float averageScore;
    private final int recordBookNum;

    private Student(Builder builder) {
        checkFields(builder);

        this.groupId = builder.groupId;
        this.averageScore = Math.round(builder.averageScore * 10f) / 10f;
        this.recordBookNum = builder.recordBookNum;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Float.compare(averageScore, student.averageScore) == 0 && recordBookNum == student.recordBookNum && Objects.equals(groupId, student.groupId);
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
                ", номер зачетной книжки = " + getRecordBookNum()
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
    private void checkFields(Builder builder) {
        if (builder.groupId.length() > 10) throw new IllegalArgumentException("Недопустимое ИД группы - " + builder.groupId + ". Введите не более 10 символов");
        if (builder.averageScore < MINAVERAGESCORE || builder.averageScore > MAXAVERAGESCORE)  throw new IllegalArgumentException("Недопустимое значение средней оценки - " + builder.averageScore);
        if (builder.recordBookNum <= 0)  throw new IllegalArgumentException("Недопустимое значение номера зачетной книжки - " + builder.recordBookNum);
    }
}

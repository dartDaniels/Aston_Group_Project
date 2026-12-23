package model;

import java.util.Objects;

public final class Student {
    private final short groupId;
    private final float averageScore;
    private final int recordBookNum;


    private Student(Builder builder) {
        if (builder.groupId <= 0) throw new IllegalArgumentException("Недопустимое значение группы - " + builder.groupId);
        if (builder.averageScore < 1 || builder.averageScore > 5)  throw new IllegalArgumentException("Недопустимое значение средней оценки - " + builder.averageScore);
        if (builder.recordBookNum <= 0)  throw new IllegalArgumentException("Недопустимое значение номера зачетной книжки - " + builder.recordBookNum);

        this.groupId = builder.groupId;
        this.averageScore = Math.round(builder.averageScore * 10f) / 10f;
        this.recordBookNum = builder.recordBookNum;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return getGroupId() == student.getGroupId() && getRecordBookNum() == student.getRecordBookNum();
    }

    @Override
    public int hashCode() {
        return Objects.hash(getGroupId(), getRecordBookNum());
    }

    @Override
    public String toString() {
        return "Студент: " +
                "группа = " + getGroupId() +
                ", средний балл = " + getAverageScore() +
                ", номер зачетной книжки = " + getRecordBookNum()
                ;
    }

    public short getGroupId() {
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
        private short groupId;
        private float averageScore;
        private int recordBookNum;

        public Builder() {
        }

        public Builder groupId(short groupId) {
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
}

package model;

import java.util.Objects;

public final class Student {
    private final short groupId;
    private final float averageScore;
    private final int recordBookNum;


    public Student(short groupId, float averageScore, int recordBookNum) {
        if (groupId <= 0) throw new IllegalArgumentException("Недопустимое значение группы - " + groupId);
        if (averageScore < 1 || averageScore > 5)  throw new IllegalArgumentException("Недопустимое значение средней оценки - " + averageScore);
        if (recordBookNum <= 0)  throw new IllegalArgumentException("Недопустимое значение номера зачетной книжки - " + recordBookNum);

        this.groupId = groupId;
        this.averageScore = Math.round(averageScore * 10f) / 10f;
        this.recordBookNum = recordBookNum;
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
}

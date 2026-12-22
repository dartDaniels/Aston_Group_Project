package model;

import java.util.Objects;

public final class Student {
    private final short groupId;
    private final float averageScore;
    private final int recordBookNum;


    public Student(short groupId, float averageScore, int recordBookNum) {
        this.groupId = groupId;
        this.averageScore = averageScore;
        this.recordBookNum = recordBookNum;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return groupId == student.groupId && Float.compare(averageScore, student.averageScore) == 0 && recordBookNum == student.recordBookNum;
    }

    @Override
    public int hashCode() {
        return Objects.hash(groupId, averageScore, recordBookNum);
    }

    @Override
    public String toString() {
        return "Студент: " +
                "группа = " + groupId +
                ", средний балл = " + averageScore +
                ", номер зачетной книжки = " + recordBookNum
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

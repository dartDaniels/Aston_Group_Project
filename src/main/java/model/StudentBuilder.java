package model;

public final class StudentBuilder {
    private short groupId;
    private float averageScore;
    private int recordBookNum;

    public StudentBuilder() {
    }

    public StudentBuilder setGroupId(short groupId) {
        this.groupId = groupId;
        return this;
    }

    public StudentBuilder setAverageScore(float averageScore) {
        this.averageScore = averageScore;
        return this;
    }

    public StudentBuilder setRecordBookNum(int recordBookNum) {
        this.recordBookNum = recordBookNum;
        return this;
    }

    public Student build() {
        return new Student(groupId, averageScore, recordBookNum);
    }
}

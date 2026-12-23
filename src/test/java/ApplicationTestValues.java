import collection.StudentList;
import model.Student;

import java.util.Random;

public class ApplicationTestValues {
    public static StudentList getStudentList1() {
        StudentList list = new StudentList();

        list.add(Student.builder().groupId((short) 101).averageScore(4.5f).recordBookNum(1001).build());
        list.add(Student.builder().groupId((short) 101).averageScore(3.8f).recordBookNum(1002).build());
        list.add(Student.builder().groupId((short) 102).averageScore(4.5f).recordBookNum(1003).build());
        list.add(Student.builder().groupId((short) 102).averageScore(5.0f).recordBookNum(1004).build());
        list.add(Student.builder().groupId((short) 104).averageScore(4.5f).recordBookNum(1005).build());
        list.add(Student.builder().groupId((short) 101).averageScore(2.9f).recordBookNum(1006).build());
        list.add(Student.builder().groupId((short) 104).averageScore(4.0f).recordBookNum(1007).build());
        list.add(Student.builder().groupId((short) 104).averageScore(4.5f).recordBookNum(1008).build());
        list.add(Student.builder().groupId((short) 102).averageScore(3.5f).recordBookNum(1009).build());
        list.add(Student.builder().groupId((short) 104).averageScore(5.0f).recordBookNum(1010).build());

        return list;
    }

    public static StudentList getStudentList2() {
        StudentList list = new StudentList();

        int totalSize = 2200500;
        int targetGroupCount = 72;
        short[] otherGroups = {101, 102, 103, 105};

        for (int i = 0; i < totalSize; i++) {
            short groupId;
            if (i < targetGroupCount) {
                groupId = 104;
            } else {
                groupId = otherGroups[i % otherGroups.length];
            }

            float avgScore = 2.5f + (i % 26) * 0.1f;
            int recordBookNum = 1001 + i;

            list.add(Student.builder()
                    .groupId(groupId)
                    .averageScore(avgScore)
                    .recordBookNum(recordBookNum)
                    .build());
        }

        return list;
    }

    public static StudentList getStudentList3() {
        StudentList list = new StudentList();

        int totalSize = 2200500;
        int targetAvgScore = 113;
        float avgScore;

        for (int i = 0; i < totalSize; i++) {
            if (i < targetAvgScore) {
                avgScore = 4.5f;
            } else {
                avgScore = 2.5f + (i % 26) * 0.1f;
                if (avgScore == 4.5f) {
                    avgScore--;
                }
            }

            int recordBookNum = 1001 + i;

            Random rand = new Random();

            short groupId = Short.valueOf(String.valueOf(rand.nextInt(1,4) + "0" + rand.nextInt(0, 9)));

            list.add(Student.builder()
                    .groupId(groupId)
                    .averageScore(avgScore)
                    .recordBookNum(recordBookNum)
                    .build());
        }

        return list;
    }
}
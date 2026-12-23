package counting;

import collection.StudentList;

import java.util.concurrent.Callable;

public class CountingByRecordBookNumStrategy implements CountingStrategy{

    @Override
    public int countInRange(StudentList studentList, int start, int end, String element) {
        int count = 0;
        for (int i = start; i < end; i++) {
            if (String.valueOf(studentList.get(i).getRecordBookNum()).equals(element)) {
                count++;
            }
        }
        return count;
    }
}

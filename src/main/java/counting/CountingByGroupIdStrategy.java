package counting;

import collection.StudentList;

public class CountingByGroupIdStrategy implements CountingStrategy{
    @Override
    public int countInRange(StudentList studentList, int start, int end, String element) {
        int count = 0;
        for (int i = start; i < end; i++) {
            if (String.valueOf(studentList.get(i).getGroupId()).equals(element)) {
                count++;
            }
        }
        return count;
    }
}

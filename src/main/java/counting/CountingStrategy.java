package counting;

import collection.StudentList;

@FunctionalInterface
public interface CountingStrategy {
    int countInRange(StudentList studentList, int start, int end, String element);
}
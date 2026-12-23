package counting;

import collection.StudentList;

import java.util.concurrent.Callable;

public class StudentCountingCallable implements Callable<Integer> {

    private final StudentList studentList;
    private final int start;
    private final int end;
    private final String element;
    private final CountingStrategy countingStrategy;

    public StudentCountingCallable(StudentList studentList,
                               int start,
                               int end,
                               String element,
                               CountingStrategy countingStrategy) {
        this.studentList = studentList;
        this.start = start;
        this.end = end;
        this.element = element;
        this.countingStrategy = countingStrategy;
    }

    @Override
    public Integer call() {
        return countingStrategy.countInRange(studentList, start, end, element);
    }
}

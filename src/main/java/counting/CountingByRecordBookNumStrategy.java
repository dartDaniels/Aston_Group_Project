package counting;

import collection.StudentList;

public class CountingByRecordBookNumStrategy implements CountingStrategy{

    @Override
    public int countInRange(StudentList studentList, int start, int end, String element) {
        int count = 0;
        for (int i = start; i < end; i++) {
            if (String.valueOf(studentList.get(i).getRecordBookNum()).equals(element)) {
                count++;
            }
        }
        System.out.println("Поток " + Thread.currentThread().getName() +
                " искал элемент " + element +
                " в промежутке от " + start +
                " до " + end +
                " и нашел " + count +
                " элементов.");
        return count;
    }
}

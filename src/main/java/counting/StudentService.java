package counting;

import logger.AppLogger;
import collection.StudentList;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class StudentService {

    private CountingStrategy countingStrategy;
    private final StudentList studentList;

    public StudentService(StudentList studentList, CountingStrategy countingStrategy) {
        if (studentList == null) {
            throw new IllegalArgumentException("Список студентов не должен быть пустым");
        }
        if (countingStrategy == null) {
            throw new IllegalArgumentException("Не выбрано поле поиска");
        }
        this.studentList = studentList;
        this.countingStrategy = countingStrategy;
    }

    public CountingStrategy getCountingStrategy() {
        return countingStrategy;
    }

    public void setCountingStrategy(CountingStrategy countingStrategy) {
        this.countingStrategy = countingStrategy;
    }

    public int printStudentCountElement(String element) {
        if (element == null || element.equals("")) {
            throw new IllegalArgumentException("Элемент не должен быть null или пустым");
        }

        int studentsSize = studentList.size();
        if (studentsSize == 0) {
            System.out.println("Найдено совпадений: 0");
            return 0;
        }

        int totalCount = 0;
        int threadsCount = Math.min(Math.max(1, Runtime.getRuntime().availableProcessors() / 2), studentsSize);
        ExecutorService pool = Executors.newFixedThreadPool(threadsCount);
        List<Future<Integer>> futures = new ArrayList<>();

        int chunkSize = studentsSize / threadsCount;
        int remainder = studentsSize % threadsCount;

        try {
            int start = 0;
            for (int i = 0; i < threadsCount; i++) {
                int currentChunk = chunkSize + (i < remainder ? 1 : 0);
                int end = start + currentChunk;

                Callable<Integer> task = new StudentCountingCallable(
                        studentList, start, end, element, countingStrategy);

                futures.add(pool.submit(task));
                start = end;
            }
            for (Future<Integer> future : futures) {
                totalCount += future.get();
            }
            System.out.println("Найдено совпадений: " + totalCount);
        } catch (Exception e) {
            AppLogger.logError("Ошибка при подсчете элемента: " + element, e);
        } finally {
            pool.shutdown();
        }
        return totalCount;
    }
}

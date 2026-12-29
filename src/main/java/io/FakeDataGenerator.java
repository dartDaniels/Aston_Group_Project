package io;

import collection.StudentList;
import logger.AppLogger;
import model.Student;

import net.datafaker.Faker;
import net.datafaker.providers.base.AbstractProvider;
import net.datafaker.providers.base.BaseProviders;

import java.io.IOException;

public class FakeDataGenerator {

    public static StudentList getRandomStudents(int size) throws IOException {
        StudentList studentsList = new StudentList();

        for (int i = 0; i < size; i++) {
            System.out.println("\n--- Запись " + (i + 1) + " из " + size + " ---");
            Student student = generateStudent();
            System.out.println(student.toString());

            try {
                studentsList.add(student);
            } catch (IllegalArgumentException e) {
                AppLogger.logError(e.getMessage(), e);
                System.out.println("Не удалось добавить запись в коллекцию: " + e.getMessage());
            }
        }

        return studentsList;
    }

    private static Student generateStudent() {
        Faker faker = new Faker();
        GroupIdGenerator groupIdGenerator = new GroupIdGenerator(faker);

        String groupId = groupIdGenerator.nextGroupId();
        float avgScore = (float) faker.number().numberBetween(100, 501) / 100;
        int recordBookNum = faker.number().numberBetween(1, Integer.MAX_VALUE);

        try {
            return new Student.Builder()
                    .groupId(groupId)
                    .averageScore(avgScore)
                    .recordBookNum(recordBookNum)
                    .build();
        } catch (Exception e) {
            AppLogger.logError(e.getMessage(), e);
            System.out.println("Ошибка создания объекта: " + e.getMessage());
        }
        return null;
    }

    public static class CustomFakeDataProvider extends Faker {
        public GroupIdGenerator groupIdGenerator() {
            return getProvider(GroupIdGenerator.class, GroupIdGenerator::new);
        }
    }

    public static class GroupIdGenerator extends AbstractProvider<BaseProviders> {
        private static final String[] LETTER = {
                "А", "Б", "В", "Г", "Д", "Е", "Ё", "Ж", "З", "И", "Й",
                "К", "Л", "М", "Н", "О", "П", "Р", "С", "Т", "У", "Ф",
                "Х", "Ц", "Ч", "Ш", "Щ", "Ъ", "Ы", "Ь", "Э", "Ю", "Я"};

        public GroupIdGenerator(BaseProviders faker) {
            super(faker);
        }

        public String nextGroupId() {
            int lettersCounter = faker.number().numberBetween(2, 5);
            StringBuilder groupId = new StringBuilder();
            for (int i = 0; i < lettersCounter; i++) {
                groupId.append(LETTER[faker.random().nextInt(LETTER.length)]);
            }
            groupId.append("-").append(faker.number().numberBetween(10, 100000));

            return groupId.toString();
        }
    }
}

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
            } catch (Exception e) {
                i--;
                AppLogger.logError(e.getMessage(), e);
            }
        }

        return studentsList;
    }

    private static Student generateStudent() {
        Faker faker = new Faker();
        GroupIdGenerator groupIdGenerator = new GroupIdGenerator(faker);

            String groupId = groupIdGenerator.nextGroupId();
            float avgScore = (float) faker.number()
                    .numberBetween((int) Student.MINAVERAGESCORE * 100, (int) Student.MAXAVERAGESCORE * 100 + 1) / 100;
            int recordBookNum = faker.number().numberBetween(1, Integer.MAX_VALUE);

            return new Student.Builder()
                    .groupId(groupId)
                    .averageScore(avgScore)
                    .recordBookNum(recordBookNum)
                    .build();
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

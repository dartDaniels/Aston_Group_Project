package io;

import logger.AppLogger;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ResultFileWriter {
    private static final Path FILE_PATH = Path.of("src/main/resources/results.log");
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public void append(String header, Iterable<?> collection) {
        if (collection == null) {
            System.out.println("Передан пустой массив в " + header);
            return;
        }

        if (Files.notExists(FILE_PATH)) {
            System.out.println("Файл '" + FILE_PATH + "' не найден. Создаю новый...");
        }

        try (PrintWriter out = new PrintWriter(
                new FileWriter(FILE_PATH.toFile(), StandardCharsets.UTF_8, true))) {
            out.println("=== " + header + " ===");
            out.println("Время: " + LocalDateTime.now().format(FMT));

            int size = 0;
            for (Object item : collection) {
                out.println(item);
                size++;
            }

            out.println("Размер: " + size + "\n");
        } catch (IOException e) {
            AppLogger.logError("Не удалось записать данные в файл " + FILE_PATH, e);
            System.err.println("Ошибка: не удалось сохранить данные в файл. Проверьте права доступа.");
        }
    }
}
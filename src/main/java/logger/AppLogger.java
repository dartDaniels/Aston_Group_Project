package logger;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.logging.FileHandler;
import java.util.logging.Formatter;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

public final class AppLogger {
    private static final String LOG_FILE = "src/main/resources/logfile.log";
    private static final Logger logger = Logger.getLogger(AppLogger.class.getName());
    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");

    static {
        try {
            FileHandler fileHandler = new FileHandler(LOG_FILE, true);
            fileHandler.setEncoding("UTF-8");
            fileHandler.setFormatter(new Formatter() {
                @Override
                public String format(LogRecord record) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(LocalDateTime.now().format(DATE_FORMAT))
                            .append(" [").append(record.getLevel().getName()).append("] ")
                            .append("[thread: ").append(Thread.currentThread().getName()).append("] ");

                    if (record.getSourceClassName() != null) {
                        sb.append(record.getSourceClassName());
                        if (record.getSourceMethodName() != null) {
                            sb.append(".").append(record.getSourceMethodName());
                        }
                        sb.append(" - ");
                    }

                    sb.append(formatMessage(record)).append(System.lineSeparator());

                    if (record.getThrown() != null) {
                        StringWriter sw = new StringWriter();
                        try (PrintWriter pw = new PrintWriter(sw)) {
                            record.getThrown().printStackTrace(pw);
                        }
                        sb.append(sw);
                    }
                    return sb.toString();
                }
            });

            logger.addHandler(fileHandler);
            logger.setUseParentHandlers(false);
        } catch (IOException e) {
            System.err.println("Не удалось настроить файл логов (" + LOG_FILE + "): " + e.getMessage());
        }
    }

    private AppLogger() {
    }

    public static void logError(String message, Throwable e) {
        log(Level.SEVERE, message, e);
    }

    public static void logInfo(String message) {
        log(Level.INFO, message, null);
    }

    private static void log(Level level, String message, Throwable e) {
        LogRecord record = new LogRecord(level, message);
        record.setThrown(e);

        StackTraceElement caller = findCaller();
        if (caller != null) {
            record.setSourceClassName(caller.getFileName() + ":" + caller.getLineNumber());
            record.setSourceMethodName(caller.getMethodName());
        }

        logger.log(record);
    }

    private static StackTraceElement findCaller() {
        StackTraceElement[] stack = Thread.currentThread().getStackTrace();
        for (int i = 1; i < stack.length; i++) {
            String className = stack[i].getClassName();
            if (!className.equals(AppLogger.class.getName())) {
                return stack[i];
            }
        }
        return null;
    }
}
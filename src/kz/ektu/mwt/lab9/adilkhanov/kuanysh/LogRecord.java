package kz.ektu.mwt.lab9.adilkhanov.kuanysh;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

// Одна запись лога: timestamp;LEVEL;message
public class LogRecord {
    public static final DateTimeFormatter TS_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final LocalDateTime timestamp;
    private final Level level;
    private final String message;

    public LogRecord(LocalDateTime timestamp, Level level, String message) {
        this.timestamp = timestamp;
        this.level = level;
        this.message = message;
    }

    // Разбор строки; при ошибке — LogParseException с причиной
    public static LogRecord parse(String line) throws LogParseException {
        String[] parts = line.split(";", 3);
        if (parts.length != 3) {
            throw new LogParseException("ожидалось 3 поля через ';', найдено " + parts.length);
        }
        LocalDateTime ts;
        try {
            ts = LocalDateTime.parse(parts[0].trim(), TS_FORMAT);
        } catch (DateTimeParseException e) {
            throw new LogParseException("некорректная дата \"" + parts[0].trim() + "\"");
        }
        Level level = Level.parse(parts[1]);
        String msg = parts[2].trim();
        if (msg.isEmpty()) {
            throw new LogParseException("пустое сообщение");
        }
        return new LogRecord(ts, level, msg);
    }

    public LocalDateTime getTimestamp() { return timestamp; }
    public LocalDate getDate() { return timestamp.toLocalDate(); }
    public Level getLevel() { return level; }
    public String getMessage() { return message; }

    @Override
    public String toString() {
        return timestamp.format(TS_FORMAT) + ";" + level + ";" + message;
    }
}

package kz.ektu.mwt.lab9.adilkhanov.kuanysh;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Чтение конфигурации фильтра: level, dateFrom, dateTo
public class FilterConfig {
    private final Level level;
    private final LocalDate dateFrom;
    private final LocalDate dateTo;

    private FilterConfig(Level level, LocalDate dateFrom, LocalDate dateTo) {
        this.level = level;
        this.dateFrom = dateFrom;
        this.dateTo = dateTo;
    }

    public static FilterConfig load(Path file) throws IOException, LogParseException {
        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        Map<String, String> props = new HashMap<>();
        for (String line : lines) {
            String s = line.trim();
            if (s.isEmpty() || s.startsWith("#")) continue;   // пустые строки и комментарии
            int eq = s.indexOf('=');
            if (eq < 0) {
                throw new LogParseException("строка конфигурации без '=': " + s);
            }
            props.put(s.substring(0, eq).trim(), s.substring(eq + 1).trim());
        }
        Level level = Level.parse(require(props, "level"));
        LocalDate from = parseDate(require(props, "dateFrom"));
        LocalDate to = parseDate(require(props, "dateTo"));
        if (from.isAfter(to)) {
            throw new LogParseException("dateFrom (" + from + ") позже dateTo (" + to + ")");
        }
        return new FilterConfig(level, from, to);
    }

    private static String require(Map<String, String> props, String key) throws LogParseException {
        String v = props.get(key);
        if (v == null || v.isEmpty()) {
            throw new LogParseException("в конфигурации нет параметра " + key);
        }
        return v;
    }

    private static LocalDate parseDate(String s) throws LogParseException {
        try {
            return LocalDate.parse(s);
        } catch (DateTimeParseException e) {
            throw new LogParseException("некорректная дата в конфигурации: " + s);
        }
    }

    // Запись подходит, если уровень совпадает и дата в диапазоне [dateFrom; dateTo]
    public boolean matches(LogRecord r) {
        LocalDate d = r.getDate();
        return r.getLevel() == level && !d.isBefore(dateFrom) && !d.isAfter(dateTo);
    }

    @Override
    public String toString() {
        return "level=" + level + ", dateFrom=" + dateFrom + ", dateTo=" + dateTo;
    }
}

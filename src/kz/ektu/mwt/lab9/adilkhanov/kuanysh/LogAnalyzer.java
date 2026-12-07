package kz.ektu.mwt.lab9.adilkhanov.kuanysh;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

// Задача 1: чтение лога, разделение по уровням и дням, отчёт
public class LogAnalyzer {

    // Чтение файла: корректные записи возвращаются, некорректные строки пишутся в invalidLog
    public static List<LogRecord> readLog(Path input, Path invalidLog) throws IOException {
        List<LogRecord> records = new ArrayList<>();
        int invalid = 0;
        try (BufferedReader reader = Files.newBufferedReader(input, StandardCharsets.UTF_8);
             BufferedWriter errors = Files.newBufferedWriter(invalidLog, StandardCharsets.UTF_8)) {
            String line;
            int lineNo = 0;
            while ((line = reader.readLine()) != null) {
                lineNo++;
                if (line.isBlank()) continue;
                try {
                    records.add(LogRecord.parse(line));
                } catch (LogParseException e) {
                    invalid++;
                    errors.write("Строка " + lineNo + ": " + e.getMessage() + " -> " + line);
                    errors.newLine();
                }
            }
        }
        System.out.println("Прочитано корректных записей: " + records.size() + ", некорректных: " + invalid
                + " (см. " + invalidLog + ")");
        return records;
    }

    // Группировка: день -> (уровень -> количество); TreeMap сортирует дни, EnumMap — уровни
    public static Map<LocalDate, Map<Level, Integer>> countByDayAndLevel(List<LogRecord> records) {
        Map<LocalDate, Map<Level, Integer>> result = new TreeMap<>();
        for (LogRecord r : records) {
            Map<Level, Integer> byLevel = result.computeIfAbsent(r.getDate(), d -> {
                Map<Level, Integer> m = new EnumMap<>(Level.class);
                for (Level l : Level.values()) m.put(l, 0);
                return m;
            });
            byLevel.merge(r.getLevel(), 1, Integer::sum);
        }
        return result;
    }

    public static void writeSummary(List<LogRecord> records, Path output) throws IOException {
        Map<LocalDate, Map<Level, Integer>> stats = countByDayAndLevel(records);
        long errors = records.stream().filter(r -> r.getLevel() == Level.ERROR).count();
        double percent = records.isEmpty() ? 0 : errors * 100.0 / records.size();

        try (BufferedWriter w = Files.newBufferedWriter(output, StandardCharsets.UTF_8)) {
            w.write("Сводка по логу (количество записей каждого уровня по дням)");
            w.newLine();
            w.write(String.format("%-12s %6s %6s %6s %6s %6s", "Дата", "DEBUG", "INFO", "WARN", "ERROR", "Всего"));
            w.newLine();
            for (Map.Entry<LocalDate, Map<Level, Integer>> e : stats.entrySet()) {
                Map<Level, Integer> m = e.getValue();
                int total = m.values().stream().mapToInt(Integer::intValue).sum();
                w.write(String.format("%-12s %6d %6d %6d %6d %6d", e.getKey(),
                        m.get(Level.DEBUG), m.get(Level.INFO), m.get(Level.WARN), m.get(Level.ERROR), total));
                w.newLine();
            }
            w.newLine();
            w.write("Всего корректных записей: " + records.size());
            w.newLine();
            w.write("Записей ERROR: " + errors);
            w.newLine();
            w.write(String.format("Процент ERROR от общего числа: %.2f%%", percent));
            w.newLine();
        }
        System.out.println("Сводка записана в " + output);
    }
}

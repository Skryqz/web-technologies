package kz.ektu.mwt.lab9.adilkhanov.kuanysh;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

// Задача 2: фильтрация записей по уровню и диапазону дат
public class LogFilter {
    public static List<LogRecord> filter(List<LogRecord> records, FilterConfig config) {
        List<LogRecord> result = new ArrayList<>();
        for (LogRecord r : records) {
            if (config.matches(r)) result.add(r);
        }
        return result;
    }

    public static void writeFiltered(List<LogRecord> records, FilterConfig config, Path output) throws IOException {
        try (BufferedWriter w = Files.newBufferedWriter(output, StandardCharsets.UTF_8)) {
            w.write("# Фильтр: " + config);
            w.newLine();
            for (LogRecord r : records) {
                w.write(r.toString());
                w.newLine();
            }
        }
        System.out.println("Отфильтровано записей: " + records.size() + ", результат в " + output);
    }
}

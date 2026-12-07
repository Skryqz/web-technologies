package kz.ektu.mwt.lab9.adilkhanov.kuanysh;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;

public class Main {
    // Все пути относительные — папка resources в корне проекта
    private static final Path RES = Paths.get("resources");
    private static final Path APP_LOG = RES.resolve("app.log");
    private static final Path INVALID_LOG = RES.resolve("log_invalid.log");
    private static final Path SUMMARY = RES.resolve("log_summary.txt");
    private static final Path FILTER_CONF = RES.resolve("log_filter.conf");
    private static final Path FILTERED = RES.resolve("log_filtered.txt");

    private static final Scanner sc = new Scanner(System.in);
    // При вводе из файла (Redirect input) введённое значение дублируется в консоль
    private static final boolean ECHO = isInputRedirected();

    private static boolean isInputRedirected() {
        try {
            return System.in.available() > 0;
        } catch (IOException e) {
            return false;
        }
    }

    private static void printFile(Path file) {
        System.out.println("----- " + file + " -----");
        try {
            for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Не удалось прочитать файл: " + e.getMessage() + " (сначала выполните нужный пункт меню)");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Аналитика логов (lab9, вариант 2) ===");
        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("1 - Сводка по логу  2 - Фильтр по конфигу  3 - Показать сводку");
            System.out.println("4 - Показать отфильтрованные  5 - Показать некорректные строки  0 - Выход");
            System.out.print("Выберите пункт: ");
            if (!sc.hasNextLine()) break;
            String input = sc.nextLine().trim();
            if (ECHO) System.out.println(input);
            try {
                int choice = Integer.parseInt(input);
                switch (choice) {
                    case 1 -> {
                        List<LogRecord> records = LogAnalyzer.readLog(APP_LOG, INVALID_LOG);
                        LogAnalyzer.writeSummary(records, SUMMARY);
                    }
                    case 2 -> {
                        FilterConfig config = FilterConfig.load(FILTER_CONF);
                        System.out.println("Конфигурация: " + config);
                        List<LogRecord> records = LogAnalyzer.readLog(APP_LOG, INVALID_LOG);
                        LogFilter.writeFiltered(LogFilter.filter(records, config), config, FILTERED);
                    }
                    case 3 -> printFile(SUMMARY);
                    case 4 -> printFile(FILTERED);
                    case 5 -> printFile(INVALID_LOG);
                    case 0 -> running = false;
                    default -> System.out.println("Ошибка: пункта " + choice + " нет в меню.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: \"" + input + "\" не является номером пункта.");
            } catch (LogParseException e) {
                System.out.println("Ошибка конфигурации: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Ошибка работы с файлом: " + e.getMessage());
            }
        }
        System.out.println("Работа завершена.");
    }
}

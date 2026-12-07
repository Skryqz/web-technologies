package kz.ektu.mwt.lab10.adilkhanov.kuanysh;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;

public class Main {
    private static final Path STUDENTS = Paths.get("resources", "students.txt");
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

    private static String read(String prompt) {
        System.out.print(prompt);
        if (!sc.hasNextLine()) return "0";
        String s = sc.nextLine().trim();
        if (ECHO) System.out.println(s);
        return s;
    }

    // Чтение студентов из файла (NIO); некорректные строки пропускаются с сообщением
    private static List<Student> load(Path file) throws IOException {
        List<Student> list = new ArrayList<>();
        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            if (line.isBlank() || line.startsWith("#")) continue;
            try {
                list.add(Student.parse(line));
            } catch (IllegalArgumentException e) {
                System.out.println("Пропущена строка " + (i + 1) + ": " + e.getMessage() + " -> " + line);
            }
        }
        return list;
    }

    private static <K> void printStats(String title, Map<K, DoubleSummaryStatistics> stats) {
        System.out.println("Группировка по полю «" + title + "»:");
        System.out.printf("  %-10s %6s %8s %8s %6s %6s%n", title, "кол-во", "сумма", "среднее", "мин", "макс");
        stats.forEach((k, s) -> System.out.printf("  %-10s %6d %8.1f %8.2f %6.1f %6.1f%n",
                k, s.getCount(), s.getSum(), s.getAverage(), s.getMin(), s.getMax()));
    }

    public static void main(String[] args) {
        List<Student> students;
        try {
            students = load(STUDENTS);
        } catch (IOException e) {
            System.out.println("Не удалось прочитать " + STUDENTS + ": " + e.getMessage());
            return;
        }
        System.out.println("=== Студенты: группировка и агрегирование (lab10, вариант 2) ===");
        System.out.println("Загружено студентов: " + students.size());

        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("1 - Список  2 - Группировка по одному полю  3 - Группа -> город  4 - Группа -> курс (средний)  0 - Выход");
            String input = read("Выберите пункт: ");
            try {
                switch (Integer.parseInt(input)) {
                    case 1 -> students.forEach(s -> System.out.println("  " + s));
                    case 2 -> {
                        String field = read("Поле (группа / город / курс): ").toLowerCase();
                        Function<Student, ?> key = switch (field) {
                            case "группа" -> Student::getGroup;
                            case "город" -> Student::getCity;
                            case "курс" -> Student::getCourse;
                            default -> throw new IllegalArgumentException("неизвестное поле \"" + field + "\"");
                        };
                        printStats(field, StudentStats.statsBy(students, key));
                    }
                    case 3 -> {
                        System.out.println("Map<Группа, Map<Город, List<Студент>>>:");
                        StudentStats.byGroupAndCity(students).forEach((group, byCity) -> {
                            System.out.println(group + ":");
                            byCity.forEach((city, list) -> {
                                System.out.println("  " + city + " (" + list.size() + "):");
                                list.forEach(s -> System.out.println("      " + s.getName() + " — " + s.getScore()));
                            });
                        });
                    }
                    case 4 -> {
                        System.out.println("Средний балл: группа -> курс");
                        StudentStats.avgByGroupAndCourse(students).forEach((group, byCourse) -> {
                            StringBuilder sb = new StringBuilder("  " + group + ": ");
                            byCourse.forEach((c, avg) -> sb.append(c).append(" курс = ").append(String.format("%.2f", avg)).append("   "));
                            System.out.println(sb.toString().stripTrailing());
                        });
                    }
                    case 0 -> running = false;
                    default -> System.out.println("Ошибка: такого пункта нет в меню.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: \"" + input + "\" не является номером пункта.");
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
        System.out.println("Работа завершена.");
    }
}

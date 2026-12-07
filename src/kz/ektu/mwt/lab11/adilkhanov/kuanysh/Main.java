package kz.ektu.mwt.lab11.adilkhanov.kuanysh;

import java.io.IOException;
import java.time.DateTimeException;
import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class Main {
    private static final ZoneId ALMATY = ZoneId.of("Asia/Almaty");
    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("dd.MM.yyyy EEE HH:mm xxx", Locale.forLanguageTag("ru"));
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

    // Рейс задаётся местным временем вылета и длительностью; прилёт — в зоне города прибытия
    private static Flight flight(String no, String from, String fromZone, String to, String toZone,
                                 String localDeparture, int hours, int minutes) {
        ZonedDateTime dep = LocalDateTime.parse(localDeparture).atZone(ZoneId.of(fromZone));
        ZonedDateTime arr = dep.plusHours(hours).plusMinutes(minutes).withZoneSameInstant(ZoneId.of(toZone));
        return new Flight(no, dep, arr, from, to);
    }

    private static List<Flight> createFlights() {
        List<Flight> list = new ArrayList<>();
        list.add(flight("KC941", "Астана", "Asia/Almaty", "Лондон", "Europe/London", "2026-12-11T08:30", 7, 40));
        list.add(flight("TK351", "Стамбул", "Europe/Istanbul", "Алматы", "Asia/Almaty", "2026-12-12T01:10", 5, 55));
        list.add(flight("EK2006", "Дубай", "Asia/Dubai", "Алматы", "Asia/Almaty", "2026-12-11T22:45", 4, 15));
        list.add(flight("KC931", "Алматы", "Asia/Almaty", "Сеул", "Asia/Seoul", "2026-12-12T23:50", 6, 10));
        list.add(flight("LH648", "Франкфурт", "Europe/Berlin", "Астана", "Asia/Almaty", "2026-12-11T21:00", 6, 40));
        list.add(flight("KC985", "Алматы", "Asia/Almaty", "Нью-Йорк", "America/New_York", "2026-12-10T23:55", 15, 20));
        return list;
    }

    private static void printTable(String title, List<Flight> flights) {
        System.out.println(title);
        String line = "-".repeat(104);
        System.out.println(line);
        System.out.printf("%-7s| %-22s| %-27s| %-27s| %s%n", "Flight", "From -> To", "Departure", "Arrival", "Duration");
        System.out.println(line);
        for (Flight f : flights) {
            System.out.printf("%-7s| %-22s| %-27s| %-27s| %s%n", f.getFlightNumber(),
                    f.getFrom() + " -> " + f.getTo(),
                    f.getDeparture().format(FMT), f.getArrival().format(FMT),
                    Flight.formatDuration(f.getFlightDuration()));
        }
        System.out.println(line);
    }

    private static List<Flight> convertAll(List<Flight> flights, ZoneId zone) {
        List<Flight> res = new ArrayList<>();
        for (Flight f : flights) res.add(TimeZoneConverter.convertToZone(f, zone));
        return res;
    }

    private static void delays(List<Flight> flights) {
        Random random = new Random();
        System.out.println("Задержки рейсов (время по Asia/Almaty):");
        for (Flight f : flights) {
            Duration delay = Duration.ofMinutes(15 + random.nextInt(106)); // 15..120 минут
            Flight old = TimeZoneConverter.convertToZone(f, ALMATY);
            Flight delayed = TimeZoneConverter.delayFlight(old, delay);
            System.out.println(f.getFlightNumber() + " " + f.getFrom() + " -> " + f.getTo()
                    + "   задержка: " + delay.toMinutes() + " мин");
            System.out.println("   было:  " + old.getDeparture().format(FMT) + "  ->  " + old.getArrival().format(FMT));
            System.out.println("   стало: " + delayed.getDeparture().format(FMT) + "  ->  " + delayed.getArrival().format(FMT)
                    + "   длительность: " + Flight.formatDuration(delayed.getFlightDuration()));
            // Выходной определяется по местному времени в городе прибытия
            DayOfWeek day = TimeZoneConverter.delayFlight(f, delay).getArrival().getDayOfWeek();
            if (day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY) {
                System.out.println("   * Прилёт в выходной — Выгодный день для отдыха");
            }
        }
    }

    public static void main(String[] args) {
        List<Flight> flights = createFlights();
        System.out.println("=== AirlineTimeConverter (lab11, вариант 2) ===");
        System.out.println("Загружено рейсов: " + flights.size());
        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("1 - Местное время  2 - Всё в Asia/Almaty  3 - В другой пояс  4 - Задержки  0 - Выход");
            String input = read("Выберите пункт: ");
            try {
                switch (Integer.parseInt(input)) {
                    case 1 -> printTable("Рейсы по местному времени городов:", flights);
                    case 2 -> printTable("Рейсы во времени Asia/Almaty:", convertAll(flights, ALMATY));
                    case 3 -> {
                        String zone = read("Введите часовой пояс (например Europe/Moscow): ");
                        ZoneId z = ZoneId.of(zone);   // DateTimeException при неверном поясе
                        printTable("Рейсы во времени " + z + ":", convertAll(flights, z));
                    }
                    case 4 -> delays(flights);
                    case 0 -> running = false;
                    default -> System.out.println("Ошибка: такого пункта нет в меню.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: \"" + input + "\" не является номером пункта.");
            } catch (DateTimeException e) {
                System.out.println("Ошибка: неизвестный часовой пояс (" + e.getMessage() + ")");
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
        System.out.println("Работа завершена.");
    }
}

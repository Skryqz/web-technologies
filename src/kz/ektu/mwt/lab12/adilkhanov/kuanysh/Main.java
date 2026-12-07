package kz.ektu.mwt.lab12.adilkhanov.kuanysh;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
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

    private static int readPositive(String prompt, int max) {
        String s = read(prompt);
        int n = Integer.parseInt(s);   // NumberFormatException обрабатывается в меню
        if (n < 1 || n > max) {
            throw new IllegalArgumentException("значение должно быть от 1 до " + max);
        }
        return n;
    }

    // Задача 1: производитель кладёт n объектов, потребитель забирает n объектов
    private static void task1(int n) throws InterruptedException {
        SingleSlot<String> slot = new SingleSlot<>();
        List<String> received = new ArrayList<>();

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= n; i++) {
                    slot.put("заказ-" + i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Производитель прерван");
            }
        }, "Производитель");

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= n; i++) {
                    received.add(slot.take());
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Потребитель прерван");
            }
        }, "Потребитель");

        consumer.start();   // потребитель стартует первым и ждёт, пока объект появится
        producer.start();
        producer.join();
        consumer.join();    // после join список received безопасно читать в main
        System.out.println("Получено объектов: " + received.size() + " -> " + received);
    }

    // Задача 2: один писатель и несколько читателей
    private static void task2(int readers) throws InterruptedException {
        final int updates = 100_000;
        final int readsPerReader = 100_000;
        ConsistentRecord record = new ConsistentRecord();

        Thread writer = new Thread(() -> {
            for (int k = 1; k <= updates; k++) {
                record.update(k);
            }
        }, "Писатель");

        List<Thread> readerThreads = new ArrayList<>();
        int[] violations = new int[readers];   // каждый читатель пишет только в свою ячейку
        for (int r = 0; r < readers; r++) {
            final int idx = r;
            readerThreads.add(new Thread(() -> {
                for (int i = 0; i < readsPerReader; i++) {
                    if (!record.read().isConsistent()) {
                        violations[idx]++;
                    }
                }
            }, "Читатель-" + (r + 1)));
        }

        writer.start();
        for (Thread t : readerThreads) t.start();
        writer.join();
        for (Thread t : readerThreads) t.join();   // join даёт happens-before для violations

        System.out.println("Писатель выполнил обновлений: " + updates + " (инвариант: b = 2a, c = 3a)");
        for (int r = 0; r < readers; r++) {
            System.out.println("  Читатель-" + (r + 1) + ": прочитано снимков " + readsPerReader
                    + ", несогласованных: " + violations[r]);
        }
        System.out.println("Итоговое состояние: " + record.read()
                + (record.read().isConsistent() ? " (согласовано)" : " (НАРУШЕНО)"));
    }

    public static void main(String[] args) {
        System.out.println("=== Многопоточность: synchronized, wait/notifyAll (lab12, вариант 2) ===");
        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("1 - Очередь без очереди (контейнер на 1 объект)  2 - Контролируемая запись  0 - Выход");
            String input = read("Выберите пункт: ");
            try {
                switch (Integer.parseInt(input)) {
                    case 1 -> task1(readPositive("Сколько объектов передать (1-20): ", 20));
                    case 2 -> task2(readPositive("Сколько потоков-читателей (1-8): ", 8));
                    case 0 -> running = false;
                    default -> System.out.println("Ошибка: такого пункта нет в меню.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: ожидалось целое число.");
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Главный поток прерван, работа остановлена.");
                running = false;
            }
        }
        System.out.println("Работа завершена.");
    }
}

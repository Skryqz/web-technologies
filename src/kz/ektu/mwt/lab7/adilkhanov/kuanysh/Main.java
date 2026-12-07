package kz.ektu.mwt.lab7.adilkhanov.kuanysh;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    // Если ввод подан из файла (Redirect input), введённые значения дублируются в консоль,
    // чтобы в выводе было видно, что ввёл пользователь
    private static final boolean ECHO = isInputRedirected();

    private static boolean isInputRedirected() {
        try {
            return System.in.available() > 0;
        } catch (java.io.IOException e) {
            return false;
        }
    }

    // Предзагрузка 15 книг
    private static Library<Book> createLibrary() {
        Library<Book> lib = new Library<>();
        lib.add(new Novel(1, "Абай жолы", "М. Әуезов", 1942));
        lib.add(new Novel(2, "Война и мир", "Л. Толстой", 1869));
        lib.add(new Novel(3, "Мастер и Маргарита", "М. Булгаков", 1967));
        lib.add(new Novel(4, "Преступление и наказание", "Ф. Достоевский", 1866));
        lib.add(new Novel(5, "Мартин Иден", "Дж. Лондон", 1909));
        lib.add(new ScienceBook(6, "Краткая история времени", "С. Хокинг", 1988));
        lib.add(new ScienceBook(7, "Эгоистичный ген", "Р. Докинз", 1976));
        lib.add(new ScienceBook(8, "Космос", "К. Саган", 1980));
        lib.add(new ScienceBook(9, "Чистый код", "Р. Мартин", 2008));
        lib.add(new ScienceBook(10, "Философия Java", "Б. Эккель", 1998));
        lib.add(new Detective(11, "Собака Баскервилей", "А. Конан Дойл", 1902));
        lib.add(new Detective(12, "Убийство в Восточном экспрессе", "А. Кристи", 1934));
        lib.add(new Detective(13, "Десять негритят", "А. Кристи", 1939));
        lib.add(new Detective(14, "Имя розы", "У. Эко", 1980));
        lib.add(new Detective(15, "Мальтийский сокол", "Д. Хэммет", 1930));
        return lib;
    }

    // Чтение непустой строки
    private static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            if (ECHO) System.out.println(s);
            if (!s.isEmpty()) return s;
            System.out.println("Ошибка: значение не может быть пустым.");
        }
    }

    // Чтение целого числа с валидацией через try/catch
    private static int readInt(String prompt) {
        while (true) {
            String s = readNonEmpty(prompt);
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: \"" + s + "\" не является числом. Повторите ввод.");
            }
        }
    }

    // Ввод жанра с проверкой: неизвестный жанр -> исключение
    private static String readGenre(Library<Book> lib) {
        while (true) {
            String g = readNonEmpty("Какой жанр хотите прочитать (" + String.join(", ", lib.getGenres()) + "): ");
            try {
                if (!lib.hasGenre(g)) {
                    throw new IllegalArgumentException("Жанр \"" + g + "\" не найден в библиотеке");
                }
                return g;
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage() + ". Повторите ввод.");
            }
        }
    }

    private static void printList(List<? extends Book> list) {
        for (Book b : list) System.out.println("  " + b);
    }

    public static void main(String[] args) {
        Library<Book> library = createLibrary();
        System.out.println("=== Библиотека электронных книг ===");
        System.out.println("Загружено книг: " + library.getAll().size());

        String name = readNonEmpty("Введите ваше имя: ");
        String genre = readGenre(library);
        UserProfile profile = new UserProfile(name, genre);
        System.out.println("Здравствуйте, " + name + "! Книги в жанре \"" + genre + "\":");
        printList(library.findByGenre(genre));

        while (true) {
            System.out.println();
            System.out.println("1 - Все книги  2 - Поиск по жанру  3 - Добавить книгу в профиль  4 - Мой профиль  0 - Выход");
            int choice = readInt("Выберите пункт: ");
            switch (choice) {
                case 1 -> printList(library.getAll());
                case 2 -> {
                    String g = readGenre(library);
                    printList(library.findByGenre(g));
                }
                case 3 -> {
                    int id = readInt("Введите ID книги: ");
                    try {
                        Book book = library.findById(id);
                        if (profile.addBook(book)) {
                            System.out.println("Книга \"" + book.getTitle() + "\" добавлена в профиль.");
                        } else {
                            System.out.println("Книга \"" + book.getTitle() + "\" уже есть в профиле.");
                        }
                    } catch (BookNotFoundException e) {
                        System.out.println("Ошибка: " + e.getMessage());
                    }
                }
                case 4 -> {
                    System.out.println("Профиль: " + profile.getName() + ", любимый жанр: " + profile.getGenre()
                            + ", книг: " + profile.getBooks().size());
                    for (Book b : profile.getBooks()) System.out.println("  " + b);
                }
                case 0 -> {
                    System.out.println("До свидания, " + profile.getName() + "!");
                    return;
                }
                default -> System.out.println("Ошибка: пункта " + choice + " нет в меню.");
            }
        }
    }
}

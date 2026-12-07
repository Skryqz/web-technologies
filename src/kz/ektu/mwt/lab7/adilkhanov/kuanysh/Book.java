package kz.ektu.mwt.lab7.adilkhanov.kuanysh;

// Абстрактный базовый класс книги
public abstract class Book {
    private final int id;
    private final String title;
    private final String author;
    private final int year;

    protected Book(int id, String title, String author, int year) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }

    // Каждый наследник возвращает свой жанр (полиморфизм)
    public abstract String getGenre();

    @Override
    public String toString() {
        return String.format("[%2d] %-9s | %-30s | %-22s | %d", id, getGenre(), title, author, year);
    }
}

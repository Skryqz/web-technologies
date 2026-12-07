package kz.ektu.mwt.lab7.adilkhanov.kuanysh;

import java.util.LinkedHashSet;
import java.util.Set;

// Профиль читателя: имя, любимый жанр и набор добавленных книг (без повторов)
public class UserProfile {
    private final String name;
    private final String genre;
    private final Set<Book> books = new LinkedHashSet<>();

    public UserProfile(String name, String genre) {
        this.name = name;
        this.genre = genre;
    }

    public String getName() { return name; }
    public String getGenre() { return genre; }
    public Set<Book> getBooks() { return books; }

    // true — книга добавлена, false — уже была в профиле
    public boolean addBook(Book book) {
        return books.add(book);
    }
}

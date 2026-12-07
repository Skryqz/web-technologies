package kz.ektu.mwt.lab7.adilkhanov.kuanysh;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

// Обобщённая библиотека: хранит только книги (T extends Book)
public class Library<T extends Book> {
    private final List<T> books = new ArrayList<>();
    // Индекс "жанр -> список книг" для быстрого поиска
    private final Map<String, List<T>> byGenre = new LinkedHashMap<>();

    public void add(T book) {
        books.add(book);
        byGenre.computeIfAbsent(book.getGenre().toLowerCase(), k -> new ArrayList<>()).add(book);
    }

    public List<T> getAll() {
        return books;
    }

    public Set<String> getGenres() {
        return byGenre.keySet();
    }

    public boolean hasGenre(String genre) {
        return byGenre.containsKey(genre.toLowerCase());
    }

    public List<T> findByGenre(String genre) {
        return byGenre.getOrDefault(genre.toLowerCase(), new ArrayList<>());
    }

    public T findById(int id) throws BookNotFoundException {
        for (T b : books) {
            if (b.getId() == id) {
                return b;
            }
        }
        throw new BookNotFoundException("Книга с ID " + id + " не найдена в библиотеке");
    }
}

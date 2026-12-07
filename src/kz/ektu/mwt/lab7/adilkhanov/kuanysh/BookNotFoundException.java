package kz.ektu.mwt.lab7.adilkhanov.kuanysh;

// Исключение: книги с таким ID нет в библиотеке
public class BookNotFoundException extends Exception {
    public BookNotFoundException(String message) {
        super(message);
    }
}

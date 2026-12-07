package kz.ektu.mwt.lab7.adilkhanov.kuanysh;

public class Detective extends Book {
    public Detective(int id, String title, String author, int year) {
        super(id, title, author, year);
    }

    @Override
    public String getGenre() { return "Детектив"; }
}

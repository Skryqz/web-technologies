package kz.ektu.mwt.lab7.adilkhanov.kuanysh;

public class Novel extends Book {
    public Novel(int id, String title, String author, int year) {
        super(id, title, author, year);
    }

    @Override
    public String getGenre() { return "Роман"; }
}

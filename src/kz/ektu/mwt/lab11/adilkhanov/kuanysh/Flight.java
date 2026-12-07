package kz.ektu.mwt.lab11.adilkhanov.kuanysh;

import java.time.Duration;
import java.time.ZonedDateTime;

// Рейс: номер, вылет и прилёт с часовыми поясами, города
public class Flight {
    private final String flightNumber;
    private final ZonedDateTime departure;
    private final ZonedDateTime arrival;
    private final String from;
    private final String to;

    public Flight(String flightNumber, ZonedDateTime departure, ZonedDateTime arrival, String from, String to) {
        if (arrival.isBefore(departure)) {
            throw new IllegalArgumentException("Прилёт рейса " + flightNumber + " раньше вылета");
        }
        this.flightNumber = flightNumber;
        this.departure = departure;
        this.arrival = arrival;
        this.from = from;
        this.to = to;
    }

    public String getFlightNumber() { return flightNumber; }
    public ZonedDateTime getDeparture() { return departure; }
    public ZonedDateTime getArrival() { return arrival; }
    public String getFrom() { return from; }
    public String getTo() { return to; }

    // Длительность считается по абсолютному времени, поэтому разные пояса не мешают
    public Duration getFlightDuration() {
        return Duration.between(departure, arrival);
    }

    public static String formatDuration(Duration d) {
        return String.format("%dч %02dм", d.toHours(), d.toMinutesPart());
    }
}

package kz.ektu.mwt.lab11.adilkhanov.kuanysh;

import java.time.Duration;
import java.time.ZoneId;

public class TimeZoneConverter {
    // Тот же момент времени, но в другой зоне (withZoneSameInstant)
    public static Flight convertToZone(Flight f, ZoneId zone) {
        return new Flight(f.getFlightNumber(),
                f.getDeparture().withZoneSameInstant(zone),
                f.getArrival().withZoneSameInstant(zone),
                f.getFrom(), f.getTo());
    }

    // Задание 2: задержка смещает и вылет, и прилёт
    public static Flight delayFlight(Flight f, Duration delay) {
        if (delay.isNegative()) {
            throw new IllegalArgumentException("Задержка не может быть отрицательной");
        }
        return new Flight(f.getFlightNumber(),
                f.getDeparture().plus(delay),
                f.getArrival().plus(delay),
                f.getFrom(), f.getTo());
    }
}

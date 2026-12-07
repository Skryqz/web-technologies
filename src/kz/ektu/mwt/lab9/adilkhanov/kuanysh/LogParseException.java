package kz.ektu.mwt.lab9.adilkhanov.kuanysh;

// Ошибка разбора строки лога или конфигурации
public class LogParseException extends Exception {
    public LogParseException(String message) {
        super(message);
    }
}

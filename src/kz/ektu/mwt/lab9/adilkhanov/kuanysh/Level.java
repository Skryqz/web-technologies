package kz.ektu.mwt.lab9.adilkhanov.kuanysh;

// Уровни логирования
public enum Level {
    DEBUG, INFO, WARN, ERROR;

    // Преобразование строки в уровень; при неизвестном уровне — исключение
    public static Level parse(String s) throws LogParseException {
        try {
            return Level.valueOf(s.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new LogParseException("неизвестный уровень \"" + s.trim() + "\"");
        }
    }
}

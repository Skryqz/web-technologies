package kz.ektu.mwt.lab12.adilkhanov.kuanysh;

// Задача 2: «Контролируемая запись». Поля a, b, c всегда меняются вместе.
// Инвариант: b = 2 * a, c = 3 * a. Запись и чтение идут под одним монитором,
// поэтому читатель никогда не увидит частично обновлённое состояние.
public class ConsistentRecord {
    private int a;
    private int b;
    private int c;

    // Неизменяемый снимок состояния
    public static final class Snapshot {
        public final int a, b, c;

        Snapshot(int a, int b, int c) {
            this.a = a;
            this.b = b;
            this.c = c;
        }

        public boolean isConsistent() {
            return b == 2 * a && c == 3 * a;
        }

        @Override
        public String toString() {
            return "a=" + a + ", b=" + b + ", c=" + c;
        }
    }

    // Все три поля меняются атомарно относительно читателей
    public synchronized void update(int k) {
        a = k;
        b = 2 * k;
        c = 3 * k;
    }

    // Читатель получает копию всех трёх полей за один захват монитора
    public synchronized Snapshot read() {
        return new Snapshot(a, b, c);
    }
}

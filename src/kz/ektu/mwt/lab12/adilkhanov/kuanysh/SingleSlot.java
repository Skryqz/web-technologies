package kz.ektu.mwt.lab12.adilkhanov.kuanysh;

// Задача 1: «Очередь без очереди» — контейнер ёмкостью ровно 1 объект.
// Синхронизация только через монитор объекта: synchronized + wait/notifyAll.
public class SingleSlot<T> {
    private T item;            // защищено монитором this
    private boolean full;      // true — в контейнере лежит объект

    // Положить объект: если контейнер занят — ждём, пока его освободят
    public synchronized void put(T value) throws InterruptedException {
        while (full) {         // while, а не if: защита от ложных пробуждений
            wait();
        }
        item = value;
        full = true;
        System.out.println("  [" + Thread.currentThread().getName() + "] положил: " + value);
        notifyAll();           // будим потребителя
    }

    // Забрать объект: если контейнер пуст — ждём, пока объект появится
    public synchronized T take() throws InterruptedException {
        while (!full) {
            wait();
        }
        T value = item;
        item = null;
        full = false;
        System.out.println("  [" + Thread.currentThread().getName() + "] забрал:  " + value);
        notifyAll();           // будим производителя
        return value;
    }
}

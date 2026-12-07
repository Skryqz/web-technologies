# web-technologies

Лабораторная работа №7 — «Библиотека электронных книг» (вариант 2).

Пакет: `kz.ektu.mwt.lab7.adilkhanov.kuanysh`

- `Book` (абстрактный) → `Novel`, `ScienceBook`, `Detective`
- `Library<T extends Book>` — обобщённая библиотека (List + Map жанр → книги), поиск по жанру и ID
- `UserProfile` — имя, жанр, Set добавленных книг
- `BookNotFoundException` — исключение при добавлении несуществующей книги
- `Main` — консольное меню (Scanner, валидация через try/catch), 15 предзагруженных книг

Орындаған: Адильханов Куаныш, 26-ИСТК-2

---

## Лабораторная работа №9 — «Аналитика логов» (вариант 2)

Пакет: `kz.ektu.mwt.lab9.adilkhanov.kuanysh`, файлы данных — папка `resources/`.

- `Level` (enum), `LogRecord`, `LogParseException`
- `LogAnalyzer` — чтение `app.log` (NIO + BufferedReader), некорректные строки → `log_invalid.log`, сводка по дням и уровням + % ERROR → `log_summary.txt`
- `FilterConfig` — чтение `log_filter.conf` (level, dateFrom, dateTo)
- `LogFilter` — записи по конфигурации → `log_filtered.txt`
- `Main` — консольное меню

---

## Лабораторная работа №10 — «Группировка и агрегирование» (вариант 2)

Пакет: `kz.ektu.mwt.lab10.adilkhanov.kuanysh`, данные — `resources/students.txt`.

- `Student` — сущность (имя, группа, курс, город, балл), разбор строки с проверкой
- `StudentStats` — Stream API: `groupingBy` + `summarizingDouble` (кол-во, сумма, среднее, мин, макс), двойная группировка `Map<Группа, Map<Город, List<Студент>>>`, `averagingDouble`
- `Main` — консольное меню

---

## Лабораторная работа №11 — «AirlineTimeConverter» (вариант 2)

Пакет: `kz.ektu.mwt.lab11.adilkhanov.kuanysh`

- `Flight` — рейс (номер, ZonedDateTime вылета/прилёта, города), `getFlightDuration()`
- `TimeZoneConverter` — `convertToZone()` (withZoneSameInstant), `delayFlight()`
- `Main` — 6 рейсов в разных поясах, таблица в Asia/Almaty, перевод в любой пояс, случайные задержки 15–120 мин, пометка для прилёта в выходной

---

## Лабораторная работа №12 — «Многопоточность» (вариант 2)

Пакет: `kz.ektu.mwt.lab12.adilkhanov.kuanysh`. Только `Thread`, `synchronized`, `wait`/`notifyAll` (без java.util.concurrent).

- `SingleSlot<T>` — «очередь без очереди»: контейнер ёмкостью 1, `put()` ждёт пока место освободится, `take()` ждёт пока объект появится
- `ConsistentRecord` — «контролируемая запись»: поля a, b, c меняются атомарно (`synchronized update`), читатели получают целостный снимок (`synchronized read`)
- `Main` — консольное меню, демонстрация обеих задач

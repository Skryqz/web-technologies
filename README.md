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

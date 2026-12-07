# web-technologies

Лабораторная работа №7 — «Библиотека электронных книг» (вариант 2).

Пакет: `kz.ektu.mwt.lab7.adilkhanov.kuanysh`

- `Book` (абстрактный) → `Novel`, `ScienceBook`, `Detective`
- `Library<T extends Book>` — обобщённая библиотека (List + Map жанр → книги), поиск по жанру и ID
- `UserProfile` — имя, жанр, Set добавленных книг
- `BookNotFoundException` — исключение при добавлении несуществующей книги
- `Main` — консольное меню (Scanner, валидация через try/catch), 15 предзагруженных книг

Орындаған: Адильханов Куаныш, 26-ИСТК-2

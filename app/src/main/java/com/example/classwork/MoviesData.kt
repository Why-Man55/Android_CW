package com.example.classwork

import java.time.LocalDate

val topMovies = listOf(
    Movie(1, "Побег из Шоушенка", LocalDate.of(1994, 9, 23)),
    Movie(2, "Крестный отец", LocalDate.of(1972, 3, 24)),
    Movie(3, "Темный рыцарь", LocalDate.of(2008, 7, 18)),
    Movie(4, "Крестный отец 2", LocalDate.of(1974, 12, 20)),
    Movie(5, "12 разгневанных мужчин", LocalDate.of(1957, 4, 10)),
    Movie(6, "Список Шиндлера", LocalDate.of(1993, 12, 15)),
    Movie(7, "Властелин колец: Возвращение короля", LocalDate.of(2003, 12, 17)),
    Movie(8, "Криминальное чтиво", LocalDate.of(1994, 10, 14)),
    Movie(9, "Властелин колец: Братство Кольца", LocalDate.of(2001, 12, 19)),
    Movie(10, "Хороший, плохой, злой", LocalDate.of(1966, 12, 23)),
    Movie(11, "Форрест Гамп", LocalDate.of(1994, 7, 6)),
    Movie(12, "Бойцовский клуб", LocalDate.of(1999, 10, 15)),
    Movie(13, "Властелин колец: Две крепости", LocalDate.of(2002, 12, 18)),
    Movie(14, "Начало", LocalDate.of(2010, 7, 16)),
    Movie(15, "Звездные войны: Империя наносит ответный удар", LocalDate.of(1980, 5, 21)),
    Movie(16, "Матрица", LocalDate.of(1999, 3, 31)),
    Movie(17, "Славные парни", LocalDate.of(1990, 9, 19)),
    Movie(18, "Интерстеллар", LocalDate.of(2014, 11, 7)),
    Movie(19, "Пролетая над гнездом кукушки", LocalDate.of(1975, 11, 19)),
    Movie(20, "Семь", LocalDate.of(1995, 9, 22))
)

fun sortMovies(movies: List<Movie>, sortType: SortType): List<Movie> {
    return when (sortType) {
        SortType.ALPHABET -> movies.sortedBy { it.title }
        SortType.ID -> movies.sortedBy { it.id }
        SortType.DATE_DESC -> movies.sortedByDescending { it.releaseDate }
    }
}

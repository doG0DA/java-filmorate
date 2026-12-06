package ru.yandex.practicum.filmorate.storage;

import ru.yandex.practicum.filmorate.model.Film;

import java.util.Collection;

public interface FilmStorage {
    public Collection<Film> getAll();

    public Film postFilm(Film newFilm);

    public Film changeFilm(Film newFilm);

    public void deleteFilm(Long id);

    public Film getFilm(Long id);
}

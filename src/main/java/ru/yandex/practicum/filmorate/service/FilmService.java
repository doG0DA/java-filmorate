package ru.yandex.practicum.filmorate.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.yandex.practicum.filmorate.exceptions.CountOfFilmsMustBeMoreThenZero;
import ru.yandex.practicum.filmorate.exceptions.ExceptionQuantityOfLikes;
import ru.yandex.practicum.filmorate.exceptions.LikeIsNotExist;
import ru.yandex.practicum.filmorate.exceptions.NotFoundException;
import ru.yandex.practicum.filmorate.model.Film;
import ru.yandex.practicum.filmorate.storage.FilmStorage;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;

@Service
@Slf4j
public class FilmService {

    private final FilmStorage filmStorage;
    private final UserService userService;

    @Autowired
    public FilmService(FilmStorage filmStorage, UserService userService) {
        this.filmStorage = filmStorage;
        this.userService = userService;
    }

    public Collection<Film> getAll() {
        return filmStorage.getAll();
    }

    public Film postFilm(Film film) {
        return filmStorage.postFilm(film);
    }

    public Film changeFilm(Film film) {
        return filmStorage.changeFilm(film);
    }

    public void deleteFilm(Long id) {
        filmStorage.deleteFilm(id);
    }

    public Film getFilm(Long id) {
        Film film = filmStorage.getFilm(id);
        if (film == null) {
            log.warn("Фильм с ID={} не найден", id);
            throw new NotFoundException("Фильм с ID=" + id + " не найден");
        }
        return film;
    }

    public void addLike(Long filmId, Long userId) {
        log.debug("Запрос на добавление лайка пользователем {} фильму {}", userId, filmId);

        Film mainFilm = getFilm(filmId);
        userService.getUser(userId);

        if (!mainFilm.getLikes().add(userId)) {
            throw new ExceptionQuantityOfLikes("Пользователь с ID=" + userId + " уже поставил лайк");
        }

        log.info("Пользователь с ID={} поставил лайк фильму {}", userId, filmId);
    }

    public void deleteLike(Long filmId, Long userId) {
        log.debug("Запрос на удаление лайка у фильма {} пользователем {}", filmId, userId);

        Film mainFilm = getFilm(filmId);
        userService.getUser(userId);

        if (!mainFilm.getLikes().remove(userId)) {
            throw new LikeIsNotExist("Пользователь с ID=" + userId + " не ставил лайк фильму");
        }

        log.info("Лайк пользователя {} удалён у фильма {}", userId, filmId);
    }

    public List<Film> mostPopularFilms(Long count) {
        log.debug("Запрос на вывод {} самых популярных фильмов", count);

        if (count < 0) {
            throw new CountOfFilmsMustBeMoreThenZero("Передано невалидное значение count: " + count);
        }

        return filmStorage.getAll().stream()
                .sorted(Comparator.comparingInt((Film film) -> film.getLikes().size()).reversed())
                .limit(count)
                .toList();
    }
}
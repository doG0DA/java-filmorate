package ru.yandex.practicum.filmorate.storage;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.yandex.practicum.filmorate.exceptions.ConditionsNotMetException;
import ru.yandex.practicum.filmorate.exceptions.NotFoundException;
import ru.yandex.practicum.filmorate.model.Film;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Component
@Slf4j
public class InMemoryFilmStorage implements FilmStorage {

    private Map<Long, Film> films = new HashMap<>();

    @Override
    public Collection<Film> getAll() {
        log.debug("Запрос на вывод всех фильмов!");
        return films.values();
    }

    @Override
    public Film postFilm(Film newFilm) {
        log.debug("Запрос на добавление фильма: {} ", newFilm.getName());
        newFilm.setId(getNextId());
        films.put(newFilm.getId(), newFilm);
        log.info("Фильм с id={} успешно добавлен", newFilm.getId());
        return newFilm;
    }

    @Override
    public Film changeFilm(Film newFilm) {
        log.debug("Запрос на обновление данных фильма: {}", newFilm);
        if (newFilm.getId() == null || newFilm.getId() <= 0) {
            log.warn("Не указан ID обновленного фильма");
            throw new ConditionsNotMetException("ID должен быть указан!");
        }

        Film oldSettigs = films.get(newFilm.getId());
        if (oldSettigs == null) {
            log.warn("Невозможно произвести обновление, фильм c ID={} не был найден", newFilm.getId());
            throw new NotFoundException("Фильм с ID " + newFilm.getId() + " не был найден!");
        }
        oldSettigs.setName(newFilm.getName());
        oldSettigs.setDescription(newFilm.getDescription());
        oldSettigs.setDuration(newFilm.getDuration());
        oldSettigs.setReleaseDate(newFilm.getReleaseDate());

        log.info("Фильма с ID={} успешно обновлен", newFilm.getId());
        return oldSettigs;
    }

    @Override
    public void deleteFilm(Long id) {
        if (films.remove(id) == null) {
            throw new NotFoundException("Фильма с ID: " + id + " нет в списке");
        }

        log.info("Фильм с ID={} успешно удален", id);
    }

    public Film getFilm(Long id) {
        return films.get(id);
    }

    private Long getNextId() {
        long currentMax = films.keySet().stream()
                .mapToLong(id -> id)
                .max()
                .orElse(0);
        return ++currentMax;
    }
}

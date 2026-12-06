package ru.yandex.practicum.filmorate.exceptions;

public class CountOfFilmsMustBeMoreThenZero extends ValidationException {
    public CountOfFilmsMustBeMoreThenZero(String message) {
        super(message);
    }
}

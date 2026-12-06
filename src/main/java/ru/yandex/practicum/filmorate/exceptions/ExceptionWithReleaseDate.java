package ru.yandex.practicum.filmorate.exceptions;

public class ExceptionWithReleaseDate extends ValidationException {
    public ExceptionWithReleaseDate(String message) {
        super(message);
    }
}

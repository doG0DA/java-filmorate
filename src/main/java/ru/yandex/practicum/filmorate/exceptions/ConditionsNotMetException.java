package ru.yandex.practicum.filmorate.exceptions;

public class ConditionsNotMetException extends ValidationException {
    public ConditionsNotMetException(String message) {
        super(message);
    }
}

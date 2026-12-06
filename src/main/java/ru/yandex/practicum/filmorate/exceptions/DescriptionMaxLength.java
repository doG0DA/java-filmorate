package ru.yandex.practicum.filmorate.exceptions;

public class DescriptionMaxLength extends ValidationException {
    public DescriptionMaxLength(String message) {
        super(message);
    }
}

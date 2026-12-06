package ru.yandex.practicum.filmorate.exceptions;

public class IncorrectEmailForm extends ValidationException {
    public IncorrectEmailForm(String message) {
        super(message);
    }
}

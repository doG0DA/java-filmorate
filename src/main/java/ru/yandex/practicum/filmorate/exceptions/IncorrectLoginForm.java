package ru.yandex.practicum.filmorate.exceptions;

public class IncorrectLoginForm extends ValidationException {
    public IncorrectLoginForm(String message) {
        super(message);
    }
}

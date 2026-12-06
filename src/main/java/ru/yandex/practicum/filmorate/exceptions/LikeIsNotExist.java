package ru.yandex.practicum.filmorate.exceptions;

public class LikeIsNotExist extends ValidationException {
    public LikeIsNotExist(String message) {
        super(message);
    }
}

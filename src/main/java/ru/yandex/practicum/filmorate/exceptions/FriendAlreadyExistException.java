package ru.yandex.practicum.filmorate.exceptions;

public class FriendAlreadyExistException extends ValidationException {
    public FriendAlreadyExistException(String message) {
        super(message);
    }
}

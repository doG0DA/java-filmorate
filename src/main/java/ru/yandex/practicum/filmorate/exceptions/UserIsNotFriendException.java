package ru.yandex.practicum.filmorate.exceptions;

public class UserIsNotFriendException extends ValidationException {
    public UserIsNotFriendException(String message) {
        super(message);
    }
}

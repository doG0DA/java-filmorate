package ru.yandex.practicum.filmorate.storage;

import ru.yandex.practicum.filmorate.model.User;

import java.util.Collection;

public interface UserStorage {
    public Collection<User> findAll();

    public User createUser(User newUser);

    public User changeUser(User newUser);

    public void deleteUser(Long id);

    public User getUser(Long id);
}

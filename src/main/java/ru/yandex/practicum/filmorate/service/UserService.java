package ru.yandex.practicum.filmorate.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.yandex.practicum.filmorate.exceptions.ConditionsNotMetException;
import ru.yandex.practicum.filmorate.exceptions.FriendAlreadyExistException;
import ru.yandex.practicum.filmorate.exceptions.NotFoundException;
import ru.yandex.practicum.filmorate.model.User;
import ru.yandex.practicum.filmorate.storage.UserStorage;

import java.util.Collection;
import java.util.List;
import java.util.Set;

@Service
@Slf4j
public class UserService {

    private final UserStorage userStorage;

    @Autowired
    public UserService(UserStorage userStorage) {
        this.userStorage = userStorage;
    }

    public Collection<User> findAll() {
        return userStorage.findAll();
    }

    public User createUser(User user) {
        return userStorage.createUser(user);
    }

    public User changeUser(User user) {
        return userStorage.changeUser(user);
    }

    public void deleteUser(Long id) {
        userStorage.deleteUser(id);
    }

    public User getUser(Long id) {
        User user = userStorage.getUser(id);
        if (user == null) {
            log.warn("Пользователь с ID={} не найден", id);
            throw new NotFoundException("Пользователь с ID=" + id + " не найден");
        }
        return user;
    }

    public void addFriend(Long userId, Long friendId) {
        log.debug("Запрос на добавление в друзья пользователя с ID={} пользователем с ID={}", friendId, userId);

        if (userId.equals(friendId)) {
            throw new ConditionsNotMetException("Нельзя добавить в друзья самого себя");
        }

        User mainUser = getUser(userId);
        User addUser = getUser(friendId);

        if (!mainUser.getFriends().add(friendId)) {
            throw new FriendAlreadyExistException("Пользователь с ID=" + friendId
                    + " уже есть в друзьях у пользователя с ID=" + userId);
        }
        addUser.getFriends().add(userId);

        log.info("Пользователи с ID={} и ID={} теперь друзья", userId, friendId);
    }

    public void deleteFriend(Long userId, Long friendId) {
        log.debug("Запрос на удаление из друзей пользователя с ID={} пользователем с ID={}", friendId, userId);

        if (userId.equals(friendId)) {
            throw new ConditionsNotMetException("Нельзя удалить из друзей самого себя");
        }

        User mainUser = getUser(userId);
        User deleteUser = getUser(friendId);

        mainUser.getFriends().remove(friendId);
        deleteUser.getFriends().remove(userId);

        log.info("Пользователь с ID={} удалён из друзей пользователя с ID={}", friendId, userId);
    }

    public List<User> getAllFriends(Long id) {
        log.debug("Запрос на вывод всех друзей пользователя с ID={}", id);

        User mainUser = getUser(id);

        log.info("Вывод друзей пользователя с ID={}", id);
        return mainUser.getFriends().stream()
                .map(userStorage::getUser)
                .toList();
    }

    public List<User> getMutualFriends(Long id, Long otherId) {
        log.debug("Запрос на вывод общих друзей пользователей {} и {}", id, otherId);

        User user = getUser(id);
        User otherUser = getUser(otherId);

        Set<Long> mainSet = user.getFriends();

        log.info("Вывод общих друзей пользователей {} и {}", id, otherId);
        return otherUser.getFriends().stream()
                .filter(mainSet::contains)
                .map(userStorage::getUser)
                .toList();
    }
}
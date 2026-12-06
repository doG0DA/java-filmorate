package ru.yandex.practicum.filmorate.storage;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.yandex.practicum.filmorate.exceptions.ConditionsNotMetException;
import ru.yandex.practicum.filmorate.exceptions.NotFoundException;
import ru.yandex.practicum.filmorate.model.User;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Component
@Slf4j
@Getter
public class InMemoryUserStorage implements UserStorage {

    private Map<Long, User> users = new HashMap<>();

    @Override
    public Collection<User> findAll() {
        log.debug("Запрос на вывод всех пользователей");
        return users.values();
    }

    @Override
    public User createUser(User newUser) {
        log.debug("Запрос на добавление пользователя {}", newUser);

        newUser.setId(getNextId());

        if (newUser.getName() == null || newUser.getName().isBlank()) {
            newUser.setName(newUser.getLogin());
        }

        users.put(newUser.getId(), newUser);

        log.info("Пользователь {} успешно добавлен", newUser.getName());
        return newUser;
    }

    @Override
    public User changeUser(User newUser) {
        log.debug("Запрос на обновление данных пользователя {}", newUser);

        if (newUser.getId() == null || newUser.getId() <= 0) {
            log.warn("Не указан ID обновленного пользователя");
            throw new ConditionsNotMetException("ID должен быть указан!");
        }

        User oldUser = users.get(newUser.getId());
        if (oldUser == null) {
            log.warn("Невозможно произвести обновление, пользователь c ID={} не был найден", newUser.getId());
            throw new NotFoundException("Фильм с ID " + newUser.getId() + " не был найден!");
        }

        oldUser.setEmail(newUser.getEmail());
        oldUser.setLogin(newUser.getLogin());

        if (newUser.getName() == null || newUser.getName().isBlank()) {
            oldUser.setName(newUser.getLogin());
        } else {
            oldUser.setName(newUser.getName());
        }

        oldUser.setBirthday(newUser.getBirthday());

        log.info("Пользователь с ID={} успешно обновлен", oldUser.getId());
        return oldUser;
    }

    public void deleteUser(Long id) {
        if (users.remove(id) == null) {
            throw new NotFoundException("Пользователь с ID= " + id + "не найден");
        }

        log.info("Пользователь с ID={} успешно удален", id);
    }

    public User getUser(Long id) {
        return users.get(id);
    }

    private Long getNextId() {
        long currentMax = users.keySet().stream()
                .mapToLong(id -> id)
                .max()
                .orElse(0);
        return ++currentMax;
    }
}

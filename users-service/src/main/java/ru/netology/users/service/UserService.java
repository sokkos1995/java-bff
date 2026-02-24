package ru.netology.users.service;

import org.springframework.stereotype.Service;
import ru.netology.users.model.User;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class UserService {

    private final Map<Long, User> users = new ConcurrentHashMap<>();

    public UserService() {
        users.put(1L, new User(1, "Иванов Иван Иванович", "г. Москва, ул. Ленина, д. 1", "+7 (495) 123-45-67", "ivanov@example.com"));
        users.put(2L, new User(2, "Петрова Мария Сергеевна", "г. Санкт-Петербург, Невский пр., д. 10", "+7 (812) 987-65-43", "petrova@example.com"));
    }

    public Optional<User> findById(Long id) {
        return Optional.ofNullable(users.get(id));
    }

    public List<User> findAll() {
        return List.copyOf(users.values());
    }
}

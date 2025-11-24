package com.vdska.lab4backend.repository.users;


import com.vdska.lab4backend.entity.User;

import java.util.Optional;

/**
 * Репозиторий для работы с пользователями.
 */
public interface UsersRepository {
    /**
     * Метод для поиска пользователя по имени.
     *
     * @param username имя пользователя.
     * @return Optional-объект, пустой, если такого объекта нет, с объектом в противном случае.
     */
    Optional<User> findByUsername(String username);

    /**
     * Метод для добавления пользователя в репозиторий.
     *
     * @param user пользователь, которого необходимо добавить.
     */
    void addUser(User user);
}

package com.vdska.lab4backend.repository.users;

import com.vdska.lab4backend.aop.logging.LoggedClass;
import com.vdska.lab4backend.entity.User;
import jakarta.ejb.Stateless;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;
import java.util.Optional;

/**
 * Реализация репозитория для работы с пользователями.
 */
@LoggedClass
@Stateless
@Named("usersRepository")
public class UsersRepositoryImpl implements UsersRepository {
    @PersistenceContext(unitName = "postgres")
    EntityManager em;

    /**
     * Метод для поиска пользователя по имени.
     *
     * @param username имя пользователя.
     * @return Optional-объект, пустой, если такого объекта нет, с объектом в противном случае.
     */
    @Override
    public Optional<User> findByUsername(String username) {
        String jpql = "SELECT u FROM User u WHERE u.username = :username";

        List<User> result = em.createQuery(jpql, User.class)
                .setParameter("username", username)
                .getResultList();

        return result.stream().findFirst();
    }

    /**
     * Метод для добавления пользователя в репозиторий.
     * @param user пользователь, которого необходимо добавить.
     */
    @Override
    public void addUser(User user) {
        em.persist(user);
    }
}

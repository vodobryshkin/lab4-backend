package com.vdska.lab4backend.repository.hits;

import com.vdska.lab4backend.aop.logging.LoggedClass;
import com.vdska.lab4backend.entity.Hit;
import com.vdska.lab4backend.entity.User;
import com.vdska.lab4backend.repository.users.UsersRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Реализация репозитория для работы с попаданиями.
 */
@LoggedClass
@Slf4j
@Stateless
@Named("hitsRepository")
public class HitsRepositoryImpl implements HitsRepository {
    @Inject
    @Named("usersRepository")
    private UsersRepository usersRepository;

    @PersistenceContext(unitName = "postgres")
    EntityManager em;

    /**
     * Метод для получения страницы попаданий по имени.
     *
     * @param username имя пользователя.
     * @param limit максимальное количество записей, которое нужно вытащить.
     * @param offset отступ от начала записей.
     * @return Optional-объект, пустой, если такого объекта нет, с объектом в противном случае.
     */
    @Override
    public List<Hit> findPageOfHitsByUsername(String username, long limit, int offset) {
        Optional<User> userOptional = usersRepository.findByUsername(username);

        if (userOptional.isEmpty()) {
            return new ArrayList<>();
        }

        User user = userOptional.get();

        String jpql = "SELECT n FROM Hit n WHERE n.user = :user ORDER BY n.dateTime DESC";

        return em.createQuery(jpql, Hit.class)
                .setParameter("user", user)
                .setFirstResult(offset)
                .setMaxResults((int) limit)
                .getResultList();
    }

    @Override
    public void addHitToUserWithUsername(String username, Hit hit) {
        Optional<User> userOptional = usersRepository.findByUsername(username);

        if (userOptional.isPresent()) {
            User user = userOptional.get();

            hit.setUser(user);

            em.persist(hit);
        }
    }

    /**
     * Метод для получения количества всех попадания в репозиторий у конкретного пользователя.
     *
     * @param username имя пользователя.
     */
    @Override
    public long countHitsToUserWithUsername(String username) {
        Optional<User> userOptional = usersRepository.findByUsername(username);

        if (userOptional.isPresent()) {
            User user = userOptional.get();

            String jpql = "SELECT COUNT(n) FROM Hit n WHERE n.user = :user";

            return em.createQuery(jpql, Long.class)
                    .setParameter("user", user)
                    .getSingleResult();
        }

        return 0;
    }
}

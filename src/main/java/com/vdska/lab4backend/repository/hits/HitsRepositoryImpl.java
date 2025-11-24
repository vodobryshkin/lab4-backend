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

    @PersistenceContext(unitName = "default")
    EntityManager em;

    @Override
    public void addHitToUserWithUsername(String username, Hit hit) {
        Optional<User> userOptional = usersRepository.findByUsername(username);

        if (userOptional.isPresent()) {
            User user = userOptional.get();

            hit.setUser(user);

            em.persist(hit);
        }
    }
}

package com.vdska.lab4backend.repository.hits;

import com.vdska.lab4backend.entity.Hit;

import java.util.List;

/**
 * Репозиторий для работы с попаданиями.
 */
public interface HitsRepository {
    /**
     * Метод для получения страницы попаданий по имени.
     *
     * @param username имя пользователя.
     * @return Optional-объект, пустой, если такого объекта нет, с объектом в противном случае.
     */
    List<Hit> findPageOfHitsByUsername(String username, long limit, int offset);


    /**
     * Метод для добавления попадания в репозиторий.
     *
     * @param username имя пользователя.
     * @param hit попадание, которое необходимо добавить.
     */
    void addHitToUserWithUsername(String username, Hit hit);

    /**
     * Метод для получения количества всех попадания в репозиторий у конкретного пользователя.
     *
     * @param username имя пользователя.
     */
    long countHitsToUserWithUsername(String username);
}

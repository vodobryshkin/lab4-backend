package com.vdska.lab4backend.service.auth;

import com.vdska.lab4backend.aop.interceptor.logging.LoggedClass;
import jakarta.ejb.Stateless;
import jakarta.inject.Named;
import org.mindrot.jbcrypt.BCrypt;

/**
 * Сервис для работы с паролями.
 * Нужен для хэширования пароля и верификации хэшированного пароля.
 */
@Stateless
@Named("hashPasswordService")
@LoggedClass
public class HashPasswordService {

    /**
     * Метод для хэширования пароля.
     *
     * @param rawPassword поступивший "сырой" пароль.
     * @return захэшированный пароль.
     */
    public String hashPassword(String rawPassword) {
        return BCrypt.hashpw(rawPassword, BCrypt.gensalt(12));
    }

    /**
     * Метод для верификации пароля.
     *
     * @param rawPassword поступивший "сырой" пароль.
     * @param hashedPassword захэшированный пароль.
     * @return результат верификации.
     */
    public boolean verifyPassword(String rawPassword, String hashedPassword) {
        return BCrypt.checkpw(rawPassword, hashedPassword);
    }
}
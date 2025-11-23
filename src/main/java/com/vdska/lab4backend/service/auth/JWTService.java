package com.vdska.lab4backend.service.auth;

import com.vdska.lab4backend.aop.interceptor.logging.LoggedClass;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.ejb.Stateless;
import jakarta.inject.Named;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;

/**
 * Сервис для работы с JWT-токенами.
 */
@Stateless
@Named("jwtService")
@LoggedClass
public class JWTService {
    private static final String SECRET =
            "change_this_to_very_long_random_secret_key_32+_chars";
    private static final SecretKey SECRET_KEY =
            Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
    private static final long TOKEN_EXPIRATION = 1000L * 60 * 60;

    /**
     * Метод для генерации JWT-токена.
     *
     * @param username имя пользователя.
     * @return сгенерированный JWT-токен с переданным ключом и продолжительностью.
     */
    public String generateToken(String username) {
        Date now = new Date();

        return Jwts.builder()
                .claims(Map.of())
                .subject(username)
                .issuedAt(now)
                .expiration(new Date(now.getTime() + TOKEN_EXPIRATION))
                .signWith(SECRET_KEY)
                .compact();
    }

    /**
     * Метод для получения имени пользователя из токена.
     *
     * @param token токен.
     * @return имя пользователя.
     */
    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    /**
     * Метод для проверки валидности токена.
     *
     * @param token токен.
     * @param expectedUsername ожидаемое имя внутри токена.
     * @return результат проверки.
     */
    public boolean isTokenValid(String token, String expectedUsername) {
        String username = extractUsername(token);
        return username.equals(expectedUsername) && !isTokenExpired(token);
    }

    // проверка на срок годности ключа
    private boolean isTokenExpired(String token) {
        Date expiration = extractAllClaims(token).getExpiration();
        return expiration.before(new Date());
    }

    // получение всех частей jwt-ключа
    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(SECRET_KEY)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}

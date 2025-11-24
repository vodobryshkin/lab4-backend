package com.vdska.lab4backend.service.auth;

import com.vdska.lab4backend.aop.logging.LoggedClass;
import com.vdska.lab4backend.dto.security.JwtTokenResponse;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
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

    private static final JwtTokenResponse TOKEN_HAS_EXPIRED =
            new JwtTokenResponse(401, false, "TOKEN_HAS_EXPIRED");
    // когда в целом некорректные данные
    private static final JwtTokenResponse TOKEN_IS_NOT_VALID =
            new JwtTokenResponse(401, false,"TOKEN_IS_NOT_VALID");
    private static final JwtTokenResponse TOKEN_IS_NOT_BEARER =
            new JwtTokenResponse(401, false,"TOKEN_IS_NOT_BEARER");
    private static final JwtTokenResponse TOKEN_IS_NULL =
            new JwtTokenResponse(401, false,"TOKEN_IS_NULL");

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
     * Метод для проверки валидности токена.
     *
     * @param bearerToken потенциальный токен.
     * @return результат проверки.
     */
    public JwtTokenResponse checkTokenValidity(String bearerToken) {
        if (bearerToken == null) {
            return TOKEN_IS_NULL;
        }

        if (!bearerToken.startsWith("Bearer ")) {
            return TOKEN_IS_NOT_BEARER;
        }

        String token = bearerToken.substring("Bearer ".length());

        try {
            Claims claims = extractAllClaims(token);

            if (claims.getExpiration().before(new Date())) {
                return TOKEN_HAS_EXPIRED;
            }

            return new JwtTokenResponse(200, true, claims.getSubject());
        } catch (JwtException | IllegalArgumentException e) {
            return TOKEN_IS_NOT_VALID;
        }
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

package com.vdska.lab4backend.service.auth;

import com.vdska.lab4backend.aop.interceptor.logging.LoggedClass;
import com.vdska.lab4backend.dto.request.AuthRequest;
import com.vdska.lab4backend.dto.response.AuthResponse;
import com.vdska.lab4backend.entity.User;
import com.vdska.lab4backend.repository.users.UsersRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.util.Optional;

/**
 * Сервис, в котором реализована логика авторизации/регистрации
 */
@Stateless
@Named("authService")
@LoggedClass
public class AuthService {
    @Inject
    @Named("usersRepository")
    private UsersRepository usersRepository;

    @Inject
    @Named("hashPasswordService")
    private HashPasswordService hashPasswordService;

    @Inject
    @Named("authValidationService")
    private AuthValidationService authValidationService;

    private static final AuthResponse OK =
            new AuthResponse(200, true, "OK", null);
    private static final AuthResponse INCORRECT_USERNAME =
            new AuthResponse(401, false, "INCORRECT_USERNAME", null);
    private static final AuthResponse INCORRECT_PASSWORD =
            new AuthResponse(401, false, "INCORRECT_PASSWORD", null);
    private static final AuthResponse USER_ALREADY_EXISTS =
            new AuthResponse(409, false, "USER_ALREADY_EXISTS", null);

    /**
     * Метод для реализации входа в приложение.
     *
     * @param authRequest запрос на вход.
     * @return результат входа.
     */
    public AuthResponse login(AuthRequest authRequest) {

        Optional<User> userOptional = usersRepository.findByUsername(authRequest.getUsername());

        if (userOptional.isEmpty()) {
            return INCORRECT_USERNAME;
        }

        User user = userOptional.get();

        if (!hashPasswordService.verifyPassword(authRequest.getPassword(),user.getHashedPassword())) {
            return INCORRECT_PASSWORD;
        }

        return OK;
    }

    /**
     * Метод для реализации регистрации в приложении.
     *
     * @param authRequest запрос на регистрацию.
     * @return результат регистрации.
     */
    public AuthResponse register(AuthRequest authRequest) {
        Optional<AuthResponse> authResponse = authValidationService.validate(authRequest);

        if (authResponse.isPresent()) {
            return authResponse.get();
        }

        Optional<User> userOptional = usersRepository.findByUsername(authRequest.getUsername());

        if (userOptional.isPresent()) {
            return USER_ALREADY_EXISTS;
        }

        String hashedPassword = hashPasswordService.hashPassword(authRequest.getPassword());

        usersRepository.addUser(new User(authRequest.getUsername(), hashedPassword));

        return OK;
    }
}
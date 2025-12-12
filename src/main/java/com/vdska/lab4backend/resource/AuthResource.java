package com.vdska.lab4backend.resource;

import com.vdska.lab4backend.aop.logging.LoggedClass;
import com.vdska.lab4backend.dto.request.AuthRequest;
import com.vdska.lab4backend.dto.response.AuthResponse;
import com.vdska.lab4backend.service.auth.AuthService;
import com.vdska.lab4backend.service.auth.JWTService;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.NewCookie;
import jakarta.ws.rs.core.Response;

/**
 * Веб-ресурс для реализации функциональности, связанной с аутентификацией пользователй.
 */
@Path("/auth")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@LoggedClass
public class AuthResource {
    @Inject
    @Named("authService")
    private AuthService authService;

    @Inject
    @Named("jwtService")
    private JWTService jwtService;

    /**
     * Метод, в котором реализуется логика при входе пользователя в аккаунт.
     *
     * @param authRequest тело поступившего запроса.
     * @return ответ на запрос.
     */
    @Path("/login")
    @POST
    public Response login(AuthRequest authRequest) {
        AuthResponse authResponse = authService.login(authRequest);

        return formResponse(authRequest.getUsername(), authResponse);
    }

    /**
     * Метод, в котором реализуется логика при регистрации пользователя на сайте.
     *
     * @param authRequest тело поступившего запроса.
     * @return ответ на запрос.
     */
    @Path("/register")
    @POST
    public Response register(AuthRequest authRequest) {
        AuthResponse authResponse = authService.register(authRequest);

        return formResponse(authRequest.getUsername(), authResponse);
    }

    // Метод, чтобы сформировать ресурс без DRY
    private Response formResponse(String username, AuthResponse authResponse) {
        if (authResponse.getCode() == 200) {
            String token = jwtService.generateToken(username);

            NewCookie cookie = new NewCookie(
                    "access_token",
                    token,
                    "/",
                    null,
                    "JWT",
                    1000 * 60 * 60 * 96,
                    false,
                    true
            );

            return Response.ok()
                    .entity(authResponse)
                    .cookie(cookie)
                    .build();
        }
        return Response.status(authResponse.getCode())
                .entity(authResponse)
                .build();
    }
}
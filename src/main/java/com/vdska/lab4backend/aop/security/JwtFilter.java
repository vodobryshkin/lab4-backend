package com.vdska.lab4backend.aop.security;

import com.vdska.lab4backend.aop.logging.LoggedClass;
import com.vdska.lab4backend.dto.security.JwtTokenResponse;
import com.vdska.lab4backend.service.auth.JWTService;
import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.ws.rs.Priorities;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.core.Cookie;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.SecurityContext;
import jakarta.ws.rs.ext.Provider;

/**
 * Фильтр для реализации проверки авторизации перед обращением к ресурсу.
 */
@Provider
@Priority(Priorities.AUTHENTICATION)
@AuthRequired
@LoggedClass
public class JwtFilter implements ContainerRequestFilter {

    private static final String TOKEN_COOKIE = "access_token";

    @Inject
    @Named("jwtService")
    private JWTService jwtService;

    @Override
    public void filter(ContainerRequestContext requestContext) {
        Cookie cookie = requestContext.getCookies().get(TOKEN_COOKIE);
        String token = cookie != null ? cookie.getValue() : null;

        String auth = (token == null || token.isBlank()) ? null : "Bearer " + token;

        JwtTokenResponse jwtTokenResponse = jwtService.checkTokenValidity(auth);

        if (jwtTokenResponse.isStatus()) {
            SecurityContext securityContext = SecurityContextImpl.builder()
                    .secure(requestContext.getSecurityContext().isSecure())
                    .username(jwtTokenResponse.getMessage())
                    .build();

            requestContext.setSecurityContext(securityContext);
            return;
        }

        requestContext.abortWith(
                Response.status(jwtTokenResponse.getCode())
                        .entity(jwtTokenResponse)
                        .build()
        );
    }
}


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
import jakarta.ws.rs.core.HttpHeaders;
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
    @Inject
    @Named("jwtService")
    private JWTService jwtService;

    /**
     * Метод для реализации фильтрации неавторизованных пользователей.
     *
     * @param requestContext контекст запроса.
     */
    @Override
    public void filter(ContainerRequestContext requestContext) {
        String authHeader = requestContext.getHeaderString(HttpHeaders.AUTHORIZATION);

        JwtTokenResponse jwtTokenResponse = jwtService.checkTokenValidity(authHeader);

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


package com.vdska.lab4backend.aop.security;

import jakarta.ws.rs.core.SecurityContext;
import lombok.Builder;

import java.security.Principal;

/**
 * Реализация интерфейса SecurityContext для установки нового контекста безопасности пользователя.
 */
@Builder
public class SecurityContextImpl implements SecurityContext {
    private String username;
    private boolean secure;

    @Override
    public Principal getUserPrincipal() {
        return () -> username;
    }

    @Override
    public boolean isUserInRole(String s) {
        return false;
    }

    @Override
    public boolean isSecure() {
        return secure;
    }

    @Override
    public String getAuthenticationScheme() {
        return "Bearer";
    }
}


package com.vdska.lab4backend.aop.security;

import jakarta.ws.rs.NameBinding;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * Аннотация для пометки ресурсов и методов ресурсов, перед доступом к которым будет проверяться JWT-токен
 */
@NameBinding
@Retention(RUNTIME)
@Target({TYPE, METHOD})
public @interface AuthRequired {}

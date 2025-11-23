package com.vdska.lab4backend.aop.interceptor.logging;

import jakarta.interceptor.InterceptorBinding;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * Аннотация для логгирования всех методов класса перед выполнением и после выполнения.
 */
@InterceptorBinding
@Target({TYPE})
@Retention(RUNTIME)
public @interface LoggedClass {}

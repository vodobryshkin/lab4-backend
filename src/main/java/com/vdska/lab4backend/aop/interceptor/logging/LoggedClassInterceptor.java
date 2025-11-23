package com.vdska.lab4backend.aop.interceptor.logging;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
import lombok.extern.slf4j.Slf4j;

/**
 * Класс-перехватчик для логгирования.
 * Проксирует методы, логгируя метод перед выполнением и после выполнения.
 */
@LoggedClass
@Interceptor
@Priority(Interceptor.Priority.APPLICATION)
@Slf4j
public class LoggedClassInterceptor {
    @AroundInvoke
    public Object logMethod(InvocationContext ctx) throws Exception {
        String className = ctx.getMethod().getDeclaringClass().getSimpleName();
        String methodName = ctx.getMethod().getName();

        log.info("В классе {} выполняется метод {}.", className, methodName);

        try {
            Object result = ctx.proceed();
            log.info("В классе {} выполнился метод {} с результатом: {}", className, methodName, result);
            return result;
        } catch (Exception e) {
            log.info("Во время выполнения метода {} из класса {} вылетело исключение: {}", methodName, className, e.getMessage());
            System.out.println("!! Exception in: " + className + "." + methodName + " -> " + e.getMessage());
            throw e;
        }
    }
}

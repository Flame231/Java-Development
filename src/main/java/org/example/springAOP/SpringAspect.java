package org.example.springAOP;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class SpringAspect {

    @Pointcut("execution(* org.example.springAOP.SenderService.send(..))")
    public void send() {
    }

    @Pointcut("execution(* org.example.springAOP.SenderService.exception(..))")
    public void throwException() {
    }

    @Around("send()")
    public Object execute(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println("Сейчас будет вызван метод send");
        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long finish = System.currentTimeMillis();
        System.out.println("Был вызван метод send");
        System.out.println("Время работы метода: " + (finish - start));
        return result;
    }


    @Before("throwException()")
    public void beforeException() {
        System.out.println("Была сгенерирована ошибка");
    }

}

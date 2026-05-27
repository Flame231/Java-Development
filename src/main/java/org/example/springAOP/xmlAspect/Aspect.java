package org.example.springAOP.xmlAspect;

import org.aspectj.lang.ProceedingJoinPoint;

public class Aspect {
    public Object sendMessage(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println("Сейчас будет вызван метод send");
        Object result = (Object) joinPoint.proceed();
        System.out.println("Был вызван метод send");
        return result;
    }

    public void throwException() throws Throwable {
        System.out.println("Сейчас будет сгенерирована ошибка");
    }
}

package org.example.springAOP.proxyAOP;

import org.example.springAOP.SenderService;
import org.example.springAOP.SpringConfiguration;
import org.springframework.aop.framework.ProxyFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ProxyApp {

    private static SenderService target;
    private static SenderService proxy;
    public static final String MESSAGE = "Новое сообщение";

    public static void init() {
        ProxyFactory proxyFactory = new ProxyFactory();
        proxyFactory.addAdvice(new Sniffer());
        proxyFactory.setTarget(target);
        proxy = (SenderService) proxyFactory.getProxy();
    }

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(SpringConfiguration.class);
        target = context.getBean(SenderService.class);
        init();
        process(MESSAGE);
        System.out.println("Перехватчик:");
        processProxy(MESSAGE);
    }

    public static void process(String message) {
        target.send(message);
    }

    public static void processProxy(String message) {
        proxy.send(message);
    }
}

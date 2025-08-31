package com.example.autowire.annotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext context1 = new AnnotationConfigApplicationContext(AppConfig.class);
        Employee employee = (Employee) context1.getBean("employee");
        System.out.println(employee.toString());

        Manager manager = (Manager) context1.getBean("manager");
        System.out.println(manager.toString());
    }
}

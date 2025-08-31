package com.examples.Compound_scan;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {
        //compound is a type of bean that auto register.
        // we use compound scan to specific to auto register the bean in that package.

        //M-1
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationCompoundScan.xml");
        Employee compound = (Employee) context.getBean("employee"); //we have to use register the value here.
        System.out.println(compound.toString());

        //M-2
        // we don't use xml file instead we use annotation
        ApplicationContext context1 = new AnnotationConfigApplicationContext(AppConfig.class);
        Employee employee = (Employee) context1.getBean("employee");
        System.out.println(employee.toString());
    }
}

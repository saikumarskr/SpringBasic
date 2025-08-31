package com.loose.coupling;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LooseCoupling {
    // to over tight coupling we use
    // interface and abstract
    //event driven architure
    // dependency injection
    public static void main(String[] args) {
        // without bean creation we use interface to obtain loose coupling
//        UserDataProvider datapro = new userDatabase();
//        userManager um = new userManager(datapro);
//        System.out.println(um.getuserdetail());
//
//        UserDataProvider webpro = new WebService();
//        userManager um1= new userManager(webpro);
//        System.out.println(um1.getuserdetail());
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationBeanLooseCoupling.xml");
        userManager uu = (userManager) context.getBean("managerdb");
        System.out.println(uu.getuserdetail());

        userManager ui = (userManager) context.getBean("managerweb");
        System.out.println(ui.getuserdetail());
    }
}
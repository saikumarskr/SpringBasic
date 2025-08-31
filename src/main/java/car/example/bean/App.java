package car.example.bean;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationBeanContent.xml");
        Features featu = (Features) context.getBean("feature");
        System.out.println(featu.toString());
        featu.show();

        //construction injection
//        Car myc = (Car) context.getBean("mycar");
//        myc.show();


        //setter injection
        Car myc3 = (Car) context.getBean("mycar");
        myc3.show();
    }
}

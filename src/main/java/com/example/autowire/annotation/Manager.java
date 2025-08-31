package com.example.autowire.annotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Manager {
    @Autowired  //field injection
    @Qualifier("employee")
    // in many project we create multiple type of same bean name and type.
    // to overcome this problem for autowired
    //Qualifier is used specify a specific bean type.
    public Employee employee;

//    @Autowired
//    public Manager(Employee employee) {
//        this.employee = employee;
//    }

    @Override
    public String toString() {
        return "Manager{" +
                "employee=" + employee +
                '}';
    }
}

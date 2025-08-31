package com.examples.Compound_scan;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component() // we can specify the name with which we want to register
public class Employee {
    // compound scan can be done using
    //1) xml
    //2) annotation
    @Value("Sai Kumar")
    public String name;

    @Value("#{4*9+2}")
    public int salary;

    @Value("${java.home}")
    public String role;

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "CompoundScan{" +
                "name='" + name + '\'' +
                ", salary=" + salary +
                ", role='" + role + '\'' +
                '}';
    }
}

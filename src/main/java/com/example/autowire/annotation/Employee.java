package com.example.autowire.annotation;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component()  // if we don't specify name it will take automatic class name with small letter.
public class Employee {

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

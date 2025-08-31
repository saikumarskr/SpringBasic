package com.example.autowire;

public class Car {
    public Features feature;

    public Car(Features feature) {
        this.feature = feature;
    }
    //    public void setFeature(Features feature) {
//        this.feature = feature;
//    }

    public void show(){
        System.out.println(feature.toString());
    }
}

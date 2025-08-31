package com.example.autowire;

public class Features {
    public String brand;
    public String colour;

    public void setBrand(String brand) {
        this.brand = brand;
    }
    public void setColour(String colour) {
        this.colour = colour;
    }

    @Override
    public String toString() {
        return "Features{" +
                "brand='" + brand + '\'' +
                ", colour='" + colour + '\'' +
                '}';
    }
    public void show(){
        System.out.println("IN the features show method () :  " + brand +" "+colour);
    }
}

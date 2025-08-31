package car.example.bean;

public class Car {
    public Features features;

    //construction injection
//    public Car(Features features) {
//        this.features = features;
//    }

    public void setFeatures(Features features) {
        this.features = features;
        System.out.println("setter is used in Car Class ");
    }

    public void show(){
        System.out.println("In my CAR : "+features.toString());
    }
}

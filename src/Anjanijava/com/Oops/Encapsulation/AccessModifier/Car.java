package Anjanijava.com.Oops.Encapsulation.AccessModifier;

public class Car {

    public String color;

    public String model;

    private double fuel;

    private long costOfPurchase;

    public Car() {

    }

    public Car(String color, String model, double fuel, long costOfPurchase) {
        this.color = color;
        this.model = model;
        this.fuel = fuel;
        this.costOfPurchase = costOfPurchase;
    }

    @Override
    public String toString() {
        return "Car{" +
                "color='" + color + '\'' +
                ", model='" + model + '\'' +
                ", fuel=" + fuel +
                ", costOfPurchase=" + costOfPurchase +
                '}';
    }


}

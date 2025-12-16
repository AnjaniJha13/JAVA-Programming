package Anjanijava.com.ClassesandObjects;

public class Car {
    //instance variables
    int noOfWheels ;

    String color;
    float price;

    float maxSpeed;

    int noOfSeats;

    float currentFuelInLitres;

    //methods

    public void start() {
        if (currentFuelInLitres == 0) {
            System.out.println("Car is out of fuel");
        } else if (currentFuelInLitres < 5) {
            System.out.println("Car is in reserved mode,please add the fuel");
            currentFuelInLitres--;
        } else {
            System.out.println("Car is started..........");
            currentFuelInLitres--;
        }
    }

    public void drive() {
        if (currentFuelInLitres == 0) {
            System.out.println("Car is out of fuel");
        } else if (currentFuelInLitres < 5) {
            System.out.println("Car is driving");
            currentFuelInLitres--;
        } else {
            System.out.println("Car driving");
            currentFuelInLitres--;
        }
    }

    public void addFuel(float fuel) {
        currentFuelInLitres += fuel;
    }

    public float getCurrentFuelLevel() {
        return currentFuelInLitres;
    }

    public float setMaxSpeed() {
        return maxSpeed;
    }

    //Constructor
    Car(String color) {
       noOfWheels = 4;
       this.color = color;
        price = 50000;
        maxSpeed =150;
        currentFuelInLitres = 2;
        noOfSeats= 5;

    }
    @Override
    protected void finalize() throws Throwable {
        System.out.println("I am in Finalize");
    }

}
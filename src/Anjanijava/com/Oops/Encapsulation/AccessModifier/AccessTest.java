package Anjanijava.com.Oops.Encapsulation.AccessModifier;

public class AccessTest {
    public static void main(String[] args) {
        Car car = new Car();
        car.color = "Red";
        car.model = "Swift";
        System.out.println(car);
       // car.costOfPurchase = 6587;

        Car newCar = new Car("Black","BMW",1,100000);
        System.out.println(newCar);
    }
}

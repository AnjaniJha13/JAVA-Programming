package Anjanijava.com.Oops.Encapsulation.AccessModifier;
import Anjanijava.com.Oops.Encapsulation.gettersetter.Car;

public class GetterTest {
    public static void main(String[] args) {
  Car car = new Car("Red","Maruti",5,850000);
  car.setColor("Blue");
  System.out.printf("%s %s",car.getColor() , car.getModel());
   }
}
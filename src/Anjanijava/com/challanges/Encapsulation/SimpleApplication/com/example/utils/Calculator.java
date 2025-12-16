package Anjanijava.com.challanges.Encapsulation.SimpleApplication.com.example.utils;

import Anjanijava.com.challanges.Encapsulation.SimpleApplication.com.example.geometry.Circle;
import Anjanijava.com.challanges.Encapsulation.SimpleApplication.com.example.geometry.Rectangle;

public class Calculator {
    public static void main(String[] args) {
        Circle cir = new Circle(5);
        Rectangle rect = new Rectangle(10,5);

        double cirArea = Math.PI * Math.pow(cir.radius,2);
        double rectArea = rect.length * rect.breadth;

        System.out.printf("Area of the circle is: %f, Area of the rectangle: %f",cirArea , rectArea);
    }
}

package Anjanijava.com.challanges.Math;
import java.util.Scanner;

public class Circle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to find Circumference and area of the circle");
        System.out.println("Enter the value of r: ");
        float r = input.nextInt();
        double circumference = 2 * (Math.PI) * r;
        double area = (Math.PI) * r * r;
        System.out.println("The circumference of the circle is " + circumference);
        System.out.println("The area of the circle is " + area);
    }
}

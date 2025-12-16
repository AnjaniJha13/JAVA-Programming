package Anjanijava.com.challanges.operations;

import java.util.Scanner;

public class FahrenheittoCelsius {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter temperature in Fahrenheit: ");
        double  F = input.nextInt();
        System.out.println("Enter temperature in Celsius: ");
        double C = (F - 32)*5/9;
        System.out.println(C);
    }

}

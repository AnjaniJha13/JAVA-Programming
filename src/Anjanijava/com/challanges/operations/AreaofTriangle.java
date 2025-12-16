package Anjanijava.com.challanges.operations;

import java.util.Scanner;

public class AreaofTriangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the base:");
        int num1 = input.nextInt();
        System.out.println("Enter the height:");
        int num2 = input.nextInt();
        double area = 0.5 * num1 * num2;
        System.out.println(area);

    }
}

package Anjanijava.com.challanges.operations;

import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter Principle Amount P: ");
        double P = input.nextInt();
        System.out.println("Enter Time T: ");
        double T = input.nextInt();
        System.out.println("Enter Rate R: ");
        double R = input.nextInt();
        double SI = (P*T*R)/100;
        System.out.println(SI);


    }

}

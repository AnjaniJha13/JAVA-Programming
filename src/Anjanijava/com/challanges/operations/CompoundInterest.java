package Anjanijava.com.challanges.operations;

import java.util.Scanner;

public class CompoundInterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter Principle Amount P: ");
        double P = input.nextInt();
        System.out.println("Enter time t: ");
        double t = input.nextInt();
        System.out.println("Enter Rate R: ");
        double R = input.nextInt();
        double CI = P*(1+R/100)*t;
        System.out.println(CI);
    }
}

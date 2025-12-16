package Anjanijava.com.ControlStatement;
import java.util.Scanner;

public class TernaryOperator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to number check\n");
        System.out.println("Please enter your first number: ");
        int num1 = input.nextInt();
        System.out.println("Please enter your second number: ");
        int num2 = input.nextInt();

        int greaterNum = num1 > num2 ? num1 : num2;
        System.out.println(greaterNum + "is the greatest Number");


    }
}

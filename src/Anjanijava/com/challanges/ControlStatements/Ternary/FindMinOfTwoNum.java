package Anjanijava.com.challanges.ControlStatements.Ternary;
import java.util.Scanner;

public class FindMinOfTwoNum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to number check\n");
        System.out.println("Please enter your first number: ");
        int num1 = input.nextInt();
        System.out.println("Please enter your second number: ");
        int num2 = input.nextInt();

        int minNum = num1 > num2 ? num2 : num1;
        System.out.println(minNum + "is the minimum number among two numbers");
    }
}

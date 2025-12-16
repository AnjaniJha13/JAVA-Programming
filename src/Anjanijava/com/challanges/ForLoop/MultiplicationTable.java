package Anjanijava.com.challanges.ForLoop;
import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to the multiplication table for num");
        System.out.println("Enter your number: ");
        int num = input.nextInt();
        for (int i = 1; i <= 10 ; i ++) {
            System.out.println(num + "X" + i + "=" + (num*i));

        }

    }
}

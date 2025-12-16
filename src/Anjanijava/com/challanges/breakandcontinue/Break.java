package Anjanijava.com.challanges.breakandcontinue;

import java.util.Scanner;

public class Break {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to the break statement example");
        while (true) {
            System.out.println("Enter your command: ");
            String command = input.next();
            if (command.equalsIgnoreCase( "exit")) {
                break;
            }
        }
        System.out.println("You have successfully exited");

    }
}

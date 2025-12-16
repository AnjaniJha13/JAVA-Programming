package Anjanijava.com.challanges.breakandcontinue;
import Anjanijava.com.Arrays.ArrayUtility;

import java.util.Scanner;

public class ContinueSumOfAllPositiveNums {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] arr = ArrayUtility.inputArray();

        int sum = 0;
        for (int num : arr) {
            if (num < 0) {
                continue;
            }
            sum += num;

        }
        System.out.println("Sum of all the positive numbers is" + sum);
    }
}

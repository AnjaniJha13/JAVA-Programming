package Anjanijava.com.Arrays;
import Anjanijava.com.challanges.Arrays.OccurrencesArray;

import java.util.Scanner;


public class Practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to delete a number from the array");
        int[] numArr = ArrayUtility.inputArray();
        reverse(numArr);
        System.out.println("Your reversed array is: ");
        ArrayUtility.displayArray(numArr);
    }

    public static void reverse(int[] arr) {
        int i = 0;
        while (i < arr.length/2) {
            int swap = arr[i];
            arr[i] = arr[(arr.length - 1) - i];
            arr[(arr.length - 1) - i] = swap;
            i++;

        }
    }

}

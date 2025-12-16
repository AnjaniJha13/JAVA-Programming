package Anjanijava.com.Arrays;

import java.util.Scanner;

public class ArrayUtility {
    public static int[] inputArray() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the size of the array: ");
        int size = sc.nextInt();
        int[] nums = new int[size];
        int i = 0;
        while (i < size) {
            System.out.println("Please enter element no" + (i+1) + ":" );
            nums[i] = sc.nextInt();
            i++;
        }
        return nums;
    }

    public static void displayArray(int[] numArray) {
        int i = 0;
        while ( i < numArray.length) {
            System.out.println(numArray[i] + " ");
            i++;
        }
        System.out.println();
    }
}

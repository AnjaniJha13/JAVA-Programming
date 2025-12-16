package Anjanijava.com.challanges.ForEach;

import Anjanijava.com.Arrays.ArrayUtility;

import java.util.Scanner;

public class NoOfOccurrences {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to find occurrences of a specific element in the array\n ");
        int[] nums = ArrayUtility.inputArray();
        System.out.println("Enter the element which you want to find for noOfOcc: ");
        int element = input.nextInt();
        int occurrences = noOfoccurrences(nums , element);
        System.out.println("Your number was found " + occurrences + " times in the array");
    }

    public static int noOfoccurrences(int[] nums, int element){
        int occ = 0;
        for (int num : nums) {
            if (num == element) {
                occ++;
            }
        }
       return occ;
    }
}

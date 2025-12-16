package Anjanijava.com.Methods;

public class Parameter {
    public static void main(String[] args) {
        System.out.println(sumTwoNumbers(4,7));
        System.out.println(sumTwoNumbers(5,9));
        System.out.println(sumTwoNumbers(-67,67));
    }

    public static int sumTwoNumbers(int first ,int second) {
        System.out.println("First Number received: " + first);
        System.out.println("Second Number received: " + second);
        int sum = first + second;
        return sum;
    }
}

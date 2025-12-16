package Anjanijava.com.Operators;

public class Unary {
    public static void main(String[] args) {
        int x  = 5;
        int y = 2;

        System.out.println(x = -y);
        System.out.println(x = ++y);
        System.out.println(x = --y);
        System.out.println(x = y++);
        System.out.println(x = y--);

        int a = 3;
        a = a + 1;

        System.out.println(a);
        a += 1;
        System.out.println(a);
        a++;
        System.out.println(a);
        ++a ;

    }
}

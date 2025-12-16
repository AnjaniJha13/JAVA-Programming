package Anjanijava.com.Mathclass;

public class Maths {
    public static void main(String[] args) {
//        System.out.println(Math.abs(-99));
//        System.out.println(Math.ceil(99.4));
//        System.out.println(Math.floor(99.4));
//        System.out.println(Math.round(99.4));
//        System.out.println(Math.round(99.7));
        System.out.println(Math.random());
        System.out.println(Math.PI);

        for(int i = 0; i < 10; i++) {
            long random = Math.round(Math.random() * 100);
            System.out.println(random);
        }
    }
}

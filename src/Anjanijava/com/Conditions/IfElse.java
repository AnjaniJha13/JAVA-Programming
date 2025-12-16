package Anjanijava.com.Conditions;

public class IfElse {
    public static void main(String[] args) {
        boolean isMale = true;
        String name = "Bob";

        System.out.println("before if");

        if (isMale) {
            System.out.println("Mr." + name); //true block
        } else {
            System.out.println("Ms." + name);
        }

        System.out.println("after if"); //false block

        boolean isSeniorCitizen = false;
        boolean isanAdult = false;

        if (isSeniorCitizen) {
            System.out.println("Hello Senior Citizen");
        } else {
            if (isanAdult) {
                System.out.println("Hello Adult");
            } else {
                System.out.println("Hello Child");
            }
        }
    }
}

package Anjanijava.com.challanges.String;

public class Concatenation {
    public static void main(String[] args) {
        String str1 = "Kit";
        String str2 = "Kat";
//        String str3 = str1 + str2;
        String str3 = str1.concat(str2);


        System.out.println(str3.toUpperCase());
    }
}

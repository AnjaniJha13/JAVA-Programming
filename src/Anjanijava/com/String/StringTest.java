package Anjanijava.com.String;

public class StringTest {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("First");
        sb.append(45);
        sb.append(" , now this is the");
        sb.append(79.42);
        System.out.println(sb);
    }
}

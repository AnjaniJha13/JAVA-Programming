package Anjanijava.com.ControlStatement;

public class BreakAndContinue {
    public static void main(String[] args) {
  //      System.out.println("Before loop");
//        for ( int i = 0; i < 1000; i++) {
//            if ( i == 101) {
//                break;
//            }
//            System.out.println(i);
//        }
//        System.out.println("Out of the loop");

        System.out.println("Before loop");
        for ( int i = 0; i < 1000; i++) {
          if ( i == 101) {
               continue;
            }
           System.out.println(i);
      }

    }
}

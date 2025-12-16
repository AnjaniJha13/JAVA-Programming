package Anjanijava.com.Methods;

public class Patterns {
    public static void main(String[] args) {
       // PrintFirstPattern();
         PrintThirdPattern();
        //   PrintSecondPattern();
    }



  public static void PrintFirstPattern() {
//      System.out.println(" * ");
//      System.out.println(" * * ");
//      System.out.println(" * * * ");
//      System.out.println(" * * * * ");
//      System.out.println(" * * * * * ");

      int rows = 0;
      while ( rows < 5) {
          System.out.print(" *");
          int i = 0;
          while ( i < rows) {
              System.out.print(" *");
              i++;
          }
          System.out.println();
          rows++;
      }
  }

        //Revers Right-half Pyramid
    public static void PrintSecondPattern() {
//        System.out.println(" * * * * * ");
//        System.out.println(" * * * * ");
//        System.out.println(" * * * ");
//        System.out.println(" * *  ");
//        System.out.println(" *  ");

        int rows = 5;
        while ( rows >= 0) {
            System.out.print("* ");
            int i = 0;
            while ( i < rows) {
                System.out.print("* ");
                i++;
            }
            System.out.println();
            rows--;
        }
    }

        //Left half Pyramid
    public static void PrintThirdPattern() {
//        System.out.println("            * ");
//        System.out.println("         *  * ");
//        System.out.println("      *  *  * ");
//        System.out.println("   *  *  *  * ");
//        System.out.println("*  *  *  *  * ");

        //keep code as 1st pattern just add spaces
        int rows = 0;
        while ( rows < 5) {
            // print spaces first
            int space = 5 - rows;
            while (space > 1) {
                System.out.print("  ");
                space--;
            }

            System.out.print("*");
            int i = 0;
            while ( i < rows) {
                System.out.print(" *");
                i++;
            }
            System.out.println();
            rows++;
        }

    }

}

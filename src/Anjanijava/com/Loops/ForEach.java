package Anjanijava.com.Loops;

public class ForEach {
    public static void main(String[] args) {
        String[] array = new String[]{
                "Ram", "Shyam", "Radhe", "Mohan", "Murari", "Murlidhar", "Krishna", "Gopal"
        };
        printArrayForEach(array);
    }

//        public static void printArray(String[] array){
//            for (int i = 0; i < array.length; i++) {
//                System.out.println(array[i]);
//            }

//    }

    public static void printArrayForEach(String[] array) {
        for ( String name: array) {
            System.out.println(name);
        }
    }
}


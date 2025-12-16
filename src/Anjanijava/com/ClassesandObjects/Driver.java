package Anjanijava.com.ClassesandObjects;

public class Driver {

    static int minAgeForDriving = 18;


    String name;
    int age;
    String dateOfLicense;

    public boolean isAllowedToDrive() {
        return this.age >= minAgeForDriving;
    }

    public static void main(String[] args) {
//        Car myCar = new Car();
//        myCar.addFuel(6);
//        myCar.drive();
//        myCar.drive();
//        myCar.drive();
//        myCar.addFuel(3);
  //        myCar.drive();
//        System.out.println(myCar.getCurrentFuelLevel());

        Car swift = new Car("Red");
       // swift.addFuel(6);
        Car thar = new Car("Black");
        thar = null;
        swift.start();
        swift.drive();
        System.out.println(swift.color);


//        Driver myDriver = new Driver();
//        myDriver.dateOfLicense = "1/Jan/2025";
//        System.out.println(minAgeForDriving);
    }
}

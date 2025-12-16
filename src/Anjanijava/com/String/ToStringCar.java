package Anjanijava.com.String;

public class ToStringCar {
    int noOfWheels;

    int noOfDoors;

    int maxSpeed;

    String name;

    String modelNumber;

    String company;

    public ToStringCar(int noOfWheels, int noOfDoors, int maxSpeed, String name, String modelNumber, String company) {
        this.noOfWheels = noOfWheels;
        this.noOfDoors = noOfDoors;
        this.maxSpeed = maxSpeed;
        this.name = name;
        this.modelNumber = modelNumber;
        this.company = company;
    }

    @Override
    public String toString() {
        return "ToStringCar{" +
                "noOfWheels=" + noOfWheels +
                ", noOfDoors=" + noOfDoors +
                ", maxSpeed=" + maxSpeed +
                ", name='" + name + '\'' +
                ", modelNumber='" + modelNumber + '\'' +
                ", company='" + company + '\'' +
                '}';
    }

    public static void main(String[] args) {
        ToStringCar swift = new ToStringCar(4,4,500,"kawasaki","5284","Suzuki");
        System.out.println(swift.toString());
    }
}

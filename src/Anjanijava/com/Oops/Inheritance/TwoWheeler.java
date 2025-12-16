package Anjanijava.com.Oops.Inheritance;

public class TwoWheeler extends Vehicle{
    TwoWheeler() {
        setNumberOfTyres(2);
        numberOfTyres = 4;
    }

    public void balance() {
        System.out.println("I am balancing on two tyres");
    }

}

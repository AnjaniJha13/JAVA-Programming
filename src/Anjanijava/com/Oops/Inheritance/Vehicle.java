package Anjanijava.com.Oops.Inheritance;

public class Vehicle {

    protected int numberOfTyres;

    public void setNumberOfTyres(int numberOfTyres) {
        this.numberOfTyres = numberOfTyres;
    }

    public void commute() {
        System.out.println("I m going from place A to place B using %d tyres ");
    }
}

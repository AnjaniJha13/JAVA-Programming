package Anjanijava.com.challanges.String;

import Anjanijava.com.String.ToStringCar;

public class Student {

    String name;
    int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String toString() {
        return "Student{" +
                "name=" + name +
                ", age=" + age +
                '}';
        }

public static void main(String[] args) {
    Student stu = new Student("Anjani",19);
    System.out.println(stu.toString());
    }
}

package Anjanijava.com.challanges.Encapsulation.Employee;

public class TestAccess {
    public static void main(String[] args) {
        Employee emp = new Employee("Paparazzi",30,30000);
        System.out.println(emp.getEmployeeDetails());
        emp.setName("Gajanan");
        System.out.println(emp.getEmployeeDetails());
    }

}

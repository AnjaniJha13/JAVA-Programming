package Anjanijava.com.challanges.Encapsulation.Bank;

public class Customer {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("001010","Rahul jain",2000);
        acc.depositMoney(100);
        System.out.println(acc.withdrawMoney(200));
        acc.depositMoney(-50);
        acc.withdrawMoney(0);

    }
}

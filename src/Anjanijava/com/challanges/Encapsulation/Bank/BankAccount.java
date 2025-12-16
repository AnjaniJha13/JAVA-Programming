package Anjanijava.com.challanges.Encapsulation.Bank;

public class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private double balance;

    public void depositMoney(double money) {
        if (money <= 0) {
            System.out.println("Invalid Deposit");
        } else {
            balance += money;
        }

    }

    public double withdrawMoney(double money) {
        if ( money <= 0) {
            System.out.println("Can't withdraw due to empty account");
        } else if(money >= 0) {
            balance -= money;
        } else {
            balance = money;
            balance = 0;
        }
        return money;
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "accountNumber=" + accountNumber +
                ", accountHolderName='" + accountHolderName + '\'' +
                ", balance=" + balance +
                '}';
    }

    public BankAccount(String accountNumber, String accountHolderName,  double accountbalance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;

    }
}

package model;
import exceptions.InsufficientFundsException;

public class PaymentAccount {

    private double balance;

    public PaymentAccount(double balance) {
        this.balance = balance;
    }

    public void withdraw(double amount) throws InsufficientFundsException {

        if (amount > balance) {
            throw new InsufficientFundsException(
                    "Insufficient funds.");
        }

        balance -= amount;
        System.out.println("Withdrawal Successful.");
        System.out.println("Remaining Balance: " + balance);

    }

}


package Main;


import model.PaymentAccount;
import exceptions.InsufficientFundsException;

public class main {

    public static void main(String[] args) {

        PaymentAccount account = new PaymentAccount(1000);

        try {
            account.withdraw(1500);
        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }

    }

}


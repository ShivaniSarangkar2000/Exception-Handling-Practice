package customexceptions;

public class BankAccount {

    private double balance;

    BankAccount(double amount) {
        this.balance = amount;
    }

    public void withDraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException(amount);

        }
        balance -= amount;

    }
}

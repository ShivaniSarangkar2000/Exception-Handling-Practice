package customexceptions;

public class InsufficientFundsException extends Exception {
    private double amount;


    @Override
    public String toString() {
        return "You don't have enough money ";
    }

    public InsufficientFundsException(double amount) {
       // super("What do you want? You don't have money? ");
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }
}

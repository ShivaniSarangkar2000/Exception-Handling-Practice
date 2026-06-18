package customexceptions;

public class Test {
    public static void main(String[] args) {
        BankAccount bankAccount = new BankAccount(10);

        try {
            bankAccount.withDraw(12);
        } catch (InsufficientFundsException e) {
            System.out.println(e); //java.lang.Exception: Insufficient Balance
        }

    }
}
//customexceptions.InsufficientFundsException: What do you want? You don't have money?

//You don't have enough money
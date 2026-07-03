

public class PaymentSystem {
    private double balance = 50000.0;

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException("Transaction denied: Balance is too low.");
        }
        balance -= amount;
    }
}
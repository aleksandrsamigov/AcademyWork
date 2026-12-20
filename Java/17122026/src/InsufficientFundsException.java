public class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String accountNumber, double balance, double amount) {
        super("на счёте " + accountNumber + " недостаточно средств: баланс " + balance
                + ", запрошено " + amount);
    }
}
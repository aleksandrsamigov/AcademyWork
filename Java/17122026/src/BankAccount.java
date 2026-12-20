import java.util.Objects;

public class BankAccount {
    private final String number;
    private final String owner;
    private double balance;

    public BankAccount(String number, String owner) {
        this.number = Objects.requireNonNull(number, "Номер счёта не должен быть null");
        this.owner = Objects.requireNonNull(owner, "Владелец счёта не должен быть null");
    }

    public String getNumber() {
        return number;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        validateAmount(amount);
        balance += amount;
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        validateAmount(amount);
        if (amount > balance) {
            throw new InsufficientFundsException(number, balance, amount);
        }
        balance -= amount;
    }

    public void transfer(BankAccount to, double amount) throws InsufficientFundsException {
        Objects.requireNonNull(to, "Счёт получателя не должен быть null");
        validateAmount(amount);
        withdraw(amount);
        to.deposit(amount);
    }

    private void validateAmount(double amount) {
        if (!Double.isFinite(amount) || amount <= 0.0) {
            throw new IllegalArgumentException("Сумма должна быть положительным конечным числом");
        }
    }

    @Override
    public String toString() {
        return "BankAccount{number='" + number + "', owner='" + owner + "', balance=" + balance + '}';
    }
}
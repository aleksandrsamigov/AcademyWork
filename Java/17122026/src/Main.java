import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        demonstratePoints();

        System.out.println();
        System.out.println("Нажмите Enter, чтобы перейти к задаче 2.");
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }

        demonstrateBankAccounts();
    }

    private static void demonstratePoints() {
        System.out.println("ЗАДАЧА 1. Класс «Точка»");
        Point first = new Point(0, 0);
        Point second = new Point(3, 4);

        System.out.println("Расстояние между " + first + " и " + second + ": " + first.distanceTo(second));
        System.out.println("Создано точек: " + Point.getCreatedCount());
    }

    private static void demonstrateBankAccounts() {
        System.out.println();
        System.out.println("ЗАДАЧА 2. Банковский счёт с исключениями");

        BankAccount alice = new BankAccount("1001", "Алиса");
        BankAccount bob = new BankAccount("1002", "Боб");
        alice.deposit(100.0);
        bob.deposit(50.0);

        try {
            alice.deposit(0.0);
        } catch (IllegalArgumentException exception) {
            System.out.println("Не удалось внести деньги: " + exception.getMessage());
        }

        try {
            alice.withdraw(200.0);
        } catch (InsufficientFundsException exception) {
            System.out.println("Не удалось снять деньги: " + exception.getMessage());
        }

        double aliceBalanceBeforeTransfer = alice.getBalance();
        double bobBalanceBeforeTransfer = bob.getBalance();
        try {
            alice.transfer(bob, 200.0);
        } catch (InsufficientFundsException exception) {
            System.out.println("Перевод не выполнен: " + exception.getMessage());
            System.out.println("Баланс отправителя: " + alice.getBalance()
                    + " (до перевода: " + aliceBalanceBeforeTransfer + ")");
            System.out.println("Баланс получателя: " + bob.getBalance()
                    + " (до перевода: " + bobBalanceBeforeTransfer + ")");
        }

        try {
            alice.transfer(bob, 25.0);
            System.out.println("Успешный перевод 25.0. " + alice);
            System.out.println(bob);
        } catch (InsufficientFundsException exception) {
            System.out.println("Перевод не выполнен: " + exception.getMessage());
        }
    }
}

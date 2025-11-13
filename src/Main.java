

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Card card = new Card(
                "0031235345",
                "1234",
                288,
                5000,
                LocalDateTime.now(),
                LocalDateTime.of(2027,1,1,0,0,0), "VISA");

        Account account = new SavingAccount(
                "1001",
                "Panhawath",
                BigDecimal.valueOf(1000.55),
                java.time.LocalDate.of(2020, 1, 1), 5.0,
                card);

        System.out.println("Welcome to Best Bank");
        do {
            System.out.println();
            System.out.println("1. Checking Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("0. Exit From Best Bank");
            System.out.print("Choose option: ");
            int option = Integer.parseInt(input.nextLine());
            System.out.println("=".repeat(50));
            switch (option) {
                case 1 -> account.displayBalance();
                case 2 -> {
                    System.out.print("Enter amount: ");
                    double amount = Double.parseDouble(input.nextLine());
                    account.deposit(BigDecimal.valueOf(amount));
                }
                case 3 -> {
                    System.out.print("Enter amount: ");
                    double amount = Double.parseDouble(input.nextLine());
                    account.withdrawal(BigDecimal.valueOf(amount));
                }
                case 0 -> System.exit(0);
                default -> System.out.println("Invalid option");
            }

        }while (true);
    }
}

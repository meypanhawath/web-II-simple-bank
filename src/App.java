

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class App {
    public static void main(String[] args) {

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

        account.displayBalance();
        System.out.println("=".repeat(50));

        account = new PayrollAccount(
                "1002",
                "Panhawath",
                BigDecimal.valueOf(2000),
                java.time.LocalDate.of(2024, 1, 1), 5.3f,
                card);

        account.displayBalance();

    }
}

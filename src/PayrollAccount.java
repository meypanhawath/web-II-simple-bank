

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class PayrollAccount extends Account {

    private float taxRate;
    private Card card;

    public float getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(float taxRate) {
        this.taxRate = taxRate;
    }

    public Card getCard() {
        return card;
    }

    public void setCard(Card card) {
        this.card = card;
    }

    public PayrollAccount(String actNo, String actName, BigDecimal balance, LocalDate issueDate, float taxRate, Card card) {
        super(actNo, actName, balance, issueDate);
        this.taxRate = taxRate;
        this.card = card;
    }

    @Override
    public void deposit(BigDecimal amount) {
        BigDecimal salaryWithTax = amount.multiply(BigDecimal.valueOf(taxRate/100));
        BigDecimal salaryWithoutTax = amount.subtract(salaryWithTax).setScale(2, RoundingMode.UP);
        if (card != null) {
            if (LocalDateTime.now().isAfter(card.getExpiredAt())){
                System.out.println("Card is expired.");
                return;
            }
            if (!card.getCardNo().equals("0031235345")) {
                System.out.println("Invalid card number");
                return;
            }
            if (card.getCsv() != 288) {
                System.out.println("Invalid CSV");
                return;
            }
            if (!card.getPin().equals("1234")){
                System.out.println("Invalid PIN");
                return;
            }
            super.deposit(salaryWithoutTax);
        }else {
            super.deposit(salaryWithoutTax);
        }
    }

    @Override
    public void withdrawal(BigDecimal amount) {
        if (card != null) {
            if (LocalDateTime.now().isAfter(card.getExpiredAt())){
                System.out.println("Card is expired.");
                return;
            }
            if (amount.compareTo(BigDecimal.valueOf(card.getOverLimit())) > 0) {
                System.out.println("Amount over limit");
                return;
            }
            if (!card.getCardNo().equals("0031235345")) {
                System.out.println("Invalid card number");
                return;
            }
            if (card.getCsv() != 288) {
                System.out.println("Invalid CSV");
                return;
            }
            if (!card.getPin().equals("1234")){
                System.out.println("Invalid PIN");
                return;
            }
            super.withdrawal(amount);
        }else {
            super.withdrawal(amount);
        }
    }

    @Override
    public void displayBalance() {
        super.displayBalance();
        System.out.println("Tax rate: " + taxRate + "%");
    }
}

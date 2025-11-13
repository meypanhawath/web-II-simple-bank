

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class SavingAccount extends Account{
    private double interestRate;
    private Card card;

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public Card getCard() {
        return card;
    }

    public void setCard(Card card) {
        this.card = card;
    }

    SavingAccount(String actNo, String actName, BigDecimal balance, LocalDate issueDate, double interestRate, Card card){
        super(actNo, actName, balance, issueDate);
        this.interestRate = interestRate;
        this.card = card;
    }

    public BigDecimal calculateInterest(){
        LocalDate today = LocalDate.now();
        Period duration = Period.between(getIssueDate(), today);
        int years = duration.getYears();

        if (years >= 1) {
            return getBalance().multiply(BigDecimal.valueOf(interestRate / 100));
        } else return BigDecimal.ZERO;
    }

    @Override
    public void displayBalance() {
        super.displayBalance();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMMM-yyyy");
        System.out.println("Transaction Date: " + LocalDateTime.now().format(formatter));
        System.out.println("Interest Rate   : " + calculateInterest());
    }

    @Override
    public void deposit(BigDecimal amount) {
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
            super.deposit(amount);
        }else {
            super.deposit(amount);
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
}

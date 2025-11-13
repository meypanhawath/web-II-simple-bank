
import javax.swing.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public abstract class Account {
    private String actNo;
    private String actName;
    private BigDecimal balance;
    private LocalDate issueDate;

    public String getActNo() {
        return actNo;
    }

    public void setActNo(String actNo) {
        this.actNo = actNo;
    }

    public String getActName() {
        return actName;
    }

    public void setActName(String actName) {
        this.actName = actName;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    Account (String actNo, String actName, BigDecimal balance, LocalDate issueDate){
        this.actNo = actNo;
        this.actName = actName;
        this.balance = balance;
        this.issueDate = issueDate;
    }

    public void deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) < 1) {
            System.out.println("Amount must be positive");
            return;
        }
        balance = balance.add(amount);
    }

    public void withdrawal(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) < 1) {
            System.out.println("Amount must be positive");
            return;
        }
        if (amount.compareTo(balance) > 0) {
            System.out.println("Insufficient balance");
            return;
        }
        balance = balance.subtract(amount);
    }

    public void displayBalance(){
        System.out.println("Account No  : " + actNo);
        System.out.println("Account Name: " + actName);
        System.out.println("Balance     : " + balance);
    }
}

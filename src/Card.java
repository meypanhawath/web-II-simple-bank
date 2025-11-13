
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Card {

    private String cardNo;
    private String pin;
    private int csv;
    private String cardType;
    private int overLimit;
    private LocalDateTime createdAt;
    private LocalDateTime expiredAt;


    public String getCardNo() {
        return cardNo;
    }

    public void setCardNo(String cardNo) {
        this.cardNo = cardNo;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public int getCsv() {
        return csv;
    }

    public void setCsv(int csv) {
        this.csv = csv;
    }

    public String getCardType() {
        return cardType;
    }

    public void setCardType(String cardType) {
        this.cardType = cardType;
    }

    public int getOverLimit() {
        return overLimit;
    }

    public void setOverLimit(int overLimit) {
        this.overLimit = overLimit;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getExpiredAt() {
        return expiredAt;
    }

    public void setExpiredAt(LocalDateTime expiredAt) {
        this.expiredAt = expiredAt;
    }

    public Card(String cardNo, String pin, int csv, int overLimit, LocalDateTime createdAt, LocalDateTime expiredAt, String cardType) {
        this.cardNo = cardNo;
        this.pin = pin;
        this.csv = csv;
        this.overLimit = overLimit;
        this.createdAt = createdAt;
        this.expiredAt = expiredAt;
        this.cardType = cardType;
    }
}

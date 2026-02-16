package objects;

import interfaces.EventData;

public class TransactionEvent implements EventData {

    private String id;
    private String userId;
    private double amount;
    private String currency;
    private String timestamp;
    private TransactionType type;

    public TransactionEvent() {
    }

    public TransactionEvent(String id, String userId, double amount, String currency, String timestamp, String type) {
        this.id = id;
        this.userId = userId;
        this.amount = amount;
        this.currency = currency;
        this.timestamp = timestamp;
        this.type = TransactionType.valueOf(type);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }

    public void setType(String type) {
        this.type = TransactionType.valueOf(type);
    }

    @Override
    public String toString() {
        return "{" +
                "id='" + id + '\'' +
                ", userId='" + userId + '\'' +
                ", amount=" + amount +
                ", currency='" + currency + '\'' +
                ", timestamp='" + timestamp + '\'' +
                ", type=" + type.toString() +
                '}';
    }
}

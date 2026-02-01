import java.time.LocalDateTime;

public class Transaction {
    private TransactionType type;
    private double amount;
    private String fromAccountNumber;
    private String toAccountNumber;
    private LocalDateTime timestamp;
    private boolean success;
    private String message;

    Transaction(TransactionType type, double amount, String fromAccountNumber, String toAccountNumber,
            LocalDateTime timestamp, boolean success, String message) {
        this.type = type;
        this.amount = amount;
        this.fromAccountNumber = fromAccountNumber;
        this.toAccountNumber = toAccountNumber;
        this.timestamp = timestamp;
        this.success = success;
        this.message = message;
    }

    TransactionType getType() {
        return this.type;
    }

    double getAmount() {
        return this.amount;
    }

    String getFromAccountNumber() {
        return this.fromAccountNumber;
    }

    String getToAccountNumber() {
        return this.toAccountNumber;
    }

    LocalDateTime getTimestamp() {
        return this.timestamp;
    }

    boolean isSuccess() {
        return this.success;
    }

    String getMessage() {
        return this.message;
    }

    String showTransaction() {
        String status = this.success ? "успех" : "ошибка";
        return this.timestamp + " " + this.type + " Сумма: " + this.amount + " Статус: " + status + " Сообщение: "
                + this.message;
    }
}

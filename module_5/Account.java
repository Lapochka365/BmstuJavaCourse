public abstract class Account {
    private String accountNumber;
    private double balance;
    private Customer owner;

    Account(String accountNumber, double balance, Customer owner) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.owner = owner;
    }

    String getAccountNumber() {
        return this.accountNumber;
    }

    double getBalance() {
        return this.balance;
    }

    void setBalance(double balance) {
        this.balance = balance;
    }

    Customer getOwner() {
        return this.owner;
    }

    boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Сумма пополнения должна быть больше 0");
            return false;
        } else {
            this.balance += amount;
            return true;
        }
    }

    abstract boolean withdraw(double amount);

    boolean transfer(Account to, double amount) {
        if (amount <= 0) {
            System.out.println("Сумма перевода должна быть больше 0");
            return false;
        } else {
            if (this.withdraw(amount)) {
                return to.deposit(amount);
            } else {
                return false;
            }
        }
    }
}

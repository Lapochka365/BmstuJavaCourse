public class CreditAccount extends Account {
    private double creditLimit;

    CreditAccount(String accountNumber, double balance, Customer owner, double creditLimit) {
        super(accountNumber, balance, owner);
        this.creditLimit = creditLimit;
    }

    @Override
    boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Сумма снятия должна быть больше 0");
            return false;
        } else {
            double balance = this.getBalance();
            if ((balance - amount) >= -this.creditLimit) {
                this.setBalance(balance - amount);
                return true;
            } else {
                System.out.println("Сумма снятия превышает кредитный лимит " + this.creditLimit);
                return false;
            }
        }
    }
}

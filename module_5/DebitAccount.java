public class DebitAccount extends Account {

    DebitAccount(String accountNumber, double balance, Customer owner) {
        super(accountNumber, balance, owner);
    }

    @Override
    boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Сумма снятия должна быть больше 0");
            return false;
        } else {
            double balance = this.getBalance();
            if (balance >= amount) {
                this.setBalance(balance - amount);
                return true;
            } else {
                System.out.println("Сумма снятия превышает остаток на счете");
                return false;
            }
        }
    }
}

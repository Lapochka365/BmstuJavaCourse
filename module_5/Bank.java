import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Optional;

public class Bank {
    private ArrayList<Customer> customers;
    private ArrayList<Account> accounts;
    private ArrayList<Transaction> transactions;

    private int nextCustomerId;
    private int nextDebitAccountId;
    private int nextCreditAccountId;

    Bank() {
        this.customers = new ArrayList<>();
        this.accounts = new ArrayList<>();
        this.transactions = new ArrayList<>();

        this.nextCustomerId = 0;

        this.nextDebitAccountId = 0;
        this.nextCreditAccountId = 0;
    }

    Customer createCustomer(String fullName) {
        Customer newCustomer = new Customer(this.nextCustomerId, fullName);
        this.customers.add(newCustomer);
        this.nextCustomerId += 1;

        return newCustomer;
    }

    Account openDebitAccount(Customer owner) {
        Account newAcc = new DebitAccount("Debit" + this.nextDebitAccountId, 0.0, owner);
        this.accounts.add(newAcc);
        this.nextDebitAccountId += 1;

        return newAcc;
    }

    Account openCreditAccount(Customer owner, double creditLimit) {
        Account newAcc = new CreditAccount("Credit" + this.nextCreditAccountId, 0.0, owner, creditLimit);
        this.accounts.add(newAcc);
        this.nextCreditAccountId += 1;

        return newAcc;
    }

    Optional<Customer> findCustomer(int id) {
        for (Customer customer : this.customers) {
            if (customer.getId() == id) {
                return Optional.of(customer);
            }
        }

        return Optional.empty();
    }

    Optional<Account> findAccount(String accountNumber) {
        for (Account acc : this.accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                return Optional.of(acc);
            }
        }

        return Optional.empty();
    }

    boolean deposit(String accountNumber, double amount) {
        Optional<Account> foundAcc = findAccount(accountNumber);

        String message;
        boolean success;

        if (foundAcc.isPresent()) {
            Account acc = foundAcc.get();
            success = acc.deposit(amount);
            if (!success) {
                message = "Не удалось пополнить на сумму " + amount + " счет " + accountNumber;
            } else {
                message = "ОК";
            }
        } else {
            message = "Не найдено счета под номером " + accountNumber;
            success = false;
        }

        Transaction transact = new Transaction(TransactionType.DEPOSIT, amount, null, accountNumber,
                LocalDateTime.now(),
                success, message);
        this.transactions.add(transact);

        return success;
    }

    boolean withdraw(String accountNumber, double amount) {
        Optional<Account> foundAcc = findAccount(accountNumber);

        String message;
        boolean success;

        if (foundAcc.isPresent()) {
            Account acc = foundAcc.get();
            success = acc.withdraw(amount);
            if (!success) {
                message = "Не удалось снять сумму " + amount + " со счета " + accountNumber;
            } else {
                message = "ОК";
            }
        } else {
            message = "Не найдено счета под номером " + accountNumber;
            success = false;
        }

        Transaction transact = new Transaction(TransactionType.WITHDRAW, amount, accountNumber, null,
                LocalDateTime.now(),
                success, message);
        this.transactions.add(transact);

        return success;
    }

    boolean transfer(String from, String to, double amount) {
        Optional<Account> foundAccFrom = findAccount(from);
        Optional<Account> foundAccTo = findAccount(to);

        String message;
        boolean success;

        if (foundAccFrom.isPresent() && foundAccTo.isPresent()) {
            Account acc = foundAccFrom.get();
            success = acc.transfer(foundAccTo.get(), amount);
            if (!success) {
                message = "Не удалось перевести сумму " + amount + " со счета " + from + " на счет " + to;
            } else {
                message = "ОК";
            }
        } else if (foundAccFrom.isEmpty() && foundAccTo.isEmpty()) {
            message = "Не найдено счетов под номерами " + from + ", " + to;
            success = false;
        } else if (foundAccFrom.isEmpty()) {
            message = "Не найдено счета под номером " + from;
            success = false;
        } else {
            message = "Не найдено счета под номером " + to;
            success = false;
        }

        Transaction transact = new Transaction(TransactionType.TRANSFER, amount, from, to, LocalDateTime.now(),
                success, message);
        this.transactions.add(transact);

        return success;
    }

    void printCustomerAccounts(int customerId) {
        for (Account acc : this.accounts) {
            if (acc.getOwner().getId() == customerId) {
                System.out.println("Счет " + acc.getAccountNumber() + ". Баланс: " + acc.getBalance());
            }
        }
    }

    void printTransactions() {
        for (Transaction transact : this.transactions) {
            System.out.println(transact.showTransaction());
        }
    }

    void printReport() {
        int debitAccounts = 0;
        int creditAccounts = 0;

        double debitBalances = 0.0;
        double creditBalances = 0.0;

        int totalTransactions = this.transactions.size();
        int successfulTransactions = 0;

        for (Account acc : this.accounts) {
            if (acc instanceof CreditAccount) {
                creditAccounts++;
                creditBalances += acc.getBalance();
            } else {
                debitAccounts++;
                debitBalances += acc.getBalance();
            }
        }

        for (Transaction transact : this.transactions) {
            if (transact.isSuccess()) {
                ++successfulTransactions;
            }
        }

        System.out.println("Дебетовые счета:");
        System.out.println("    Открыто: " + debitAccounts);
        System.out.println("    Суммарный баланс: " + debitBalances);

        System.out.println("Кредитные счета:");
        System.out.println("    Открыто: " + creditAccounts);
        System.out.println("    Суммарный баланс: " + creditBalances);

        System.out.println("Всего проведено транзакций: " + totalTransactions);
        System.out.println("    Из них успешно: " + successfulTransactions);
        System.out.println("    Из них с ошибкой: " + (totalTransactions - successfulTransactions));
    }
}

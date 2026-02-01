import java.util.Optional;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Bank bank = new Bank();

    public static void main(String[] args) {
        while (true) {
            System.out.println("Выберете следующее действие из списка:");
            System.out.println("1.	Создать клиента");
            System.out.println("2.	Открыть дебетовый счёт");
            System.out.println("3.	Открыть кредитный счёт");
            System.out.println("4.	Пополнить");
            System.out.println("5.	Снять");
            System.out.println("6.	Перевести");
            System.out.println("7.	Показать счёта клиента");
            System.out.println("8.	Показать транзакции");
            System.out.println("9.	Отчёт банка");
            System.out.println("10.	Выход");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> createCustomer();
                case 2 -> openDebitAccount();
                case 3 -> openCreditAccount();
                case 4 -> deposit();
                case 5 -> withdraw();
                case 6 -> transfer();
                case 7 -> showCustomerAccounts();
                case 8 -> bank.printTransactions();
                case 9 -> bank.printReport();
                case 10 -> {
                    System.out.println("Завершение работы. Всего доброго!");
                    return;
                }
                default -> {
                    System.out.println("Некорректный ввод");
                }
            }

            System.out.println();
        }
    }

    private static int readInt(String prompt) {
        System.out.println(prompt);
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private static double readDouble(String prompt) {
        System.out.println(prompt);
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }

    private static String readString(String prompt) {
        System.out.println(prompt);
        return scanner.nextLine();
    }

    private static void createCustomer() {
        String name = readString("Введите ФИО клиента: ");
        Customer cust = bank.createCustomer(name);
        System.out.println("Клиент с ФИО " + cust.getFullName() + " и ID " + cust.getId() + " создан");
    }

    private static void openDebitAccount() {
        int customerId = readInt("Введите ID клиента: ");

        Optional<Customer> customer = bank.findCustomer(customerId);
        if (customer.isEmpty()) {
            System.out.println("Клиент с ID " + customerId + " не найден");
            return;
        }
        Account acc = bank.openDebitAccount(customer.get());
        System.out.println("Дебетовый счёт " + acc.getAccountNumber() + " для клиента " + customerId + " создан");
    }

    private static void openCreditAccount() {
        int customerId = readInt("Введите ID клиента: ");

        Optional<Customer> customer = bank.findCustomer(customerId);
        if (customer.isEmpty()) {
            System.out.println("Клиент с ID " + customerId + " не найден");
            return;
        }

        double creditLimit = readDouble("Введите кредитный лимит: ");
        Account acc = bank.openCreditAccount(customer.get(), creditLimit);
        System.out.println("Кредитный счёт " + acc.getAccountNumber() + " для клиента " + customerId + " создан");
    }

    private static void deposit() {
        String accNum = readString("Введите номер счёта: ");
        double amount = readDouble("Введите сумму: ");

        if (bank.deposit(accNum, amount)) {
            System.out.println("Счёт пополнен");
        }
    }

    private static void withdraw() {
        String accNum = readString("Введите номер счёта: ");
        double amount = readDouble("Введите сумму: ");

        if (bank.withdraw(accNum, amount)) {
            System.out.println("Снятие выполнено");
        }
    }

    private static void transfer() {
        String from = readString("Счёт отправителя: ");
        String to = readString("Счёт получателя: ");
        double amount = readDouble("Сумма перевода: ");

        if (bank.transfer(from, to, amount)) {
            System.out.println("Перевод выполнен");
        }
    }

    private static void showCustomerAccounts() {
        int customerId = readInt("Введите ID клиента: ");
        bank.printCustomerAccounts(customerId);
    }
}

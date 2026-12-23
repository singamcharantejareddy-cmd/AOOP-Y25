
import java.util.*;

// External gateway interfaces
interface GatewayA {
    void makePayment(double amount);
}

interface GatewayB {
    void sendMoney(double value);
}

// Adapter
class GatewayAAdapter {
    private GatewayA gateway;

    GatewayAAdapter(GatewayA gateway) {
        this.gateway = gateway;
    }

    void pay(double amount) {
        gateway.makePayment(amount);
    }
}

// Gateway implementation
class MyGatewayA implements GatewayA {
    public void makePayment(double amount) {
        System.out.println("Gateway A payment: " + amount);
    }
}

// Decorator
interface Transaction {
    void execute();
}

class BasicTransaction implements Transaction {
    public void execute() {
        System.out.println("Transaction executed");
    }
}

class LoggingDecorator implements Transaction {
    private Transaction transaction;

    LoggingDecorator(Transaction transaction) {
        this.transaction = transaction;
    }

    public void execute() {
        System.out.println("Transaction logging");
        transaction.execute();
    }
}

class SecurityDecorator implements Transaction {
    private Transaction transaction;

    SecurityDecorator(Transaction transaction) {
        this.transaction = transaction;
    }

    public void execute() {
        System.out.println("Security validation");
        transaction.execute();
    }
}

// Proxy
class TransactionProxy implements Transaction {
    private Transaction transaction;

    TransactionProxy(Transaction transaction) {
        this.transaction = transaction;
    }

    public void execute() {
        System.out.println("Proxy: Access verified");
        transaction.execute();
    }
}

// Composite
interface Account {
    void showBalance();
}

class SavingsAccount implements Account {
    public void showBalance() {
        System.out.println("Savings Account Balance: 10000");
    }
}

class AccountGroup implements Account {
    private List<Account> accounts = new ArrayList<>();

    void add(Account account) {
        accounts.add(account);
    }

    public void showBalance() {
        for (Account account : accounts)
            account.showBalance();
    }
}

// Strategy
interface Validation {
    boolean validate(double amount);
}

class NormalValidation implements Validation {
    public boolean validate(double amount) {
        return amount > 0;
    }
}

// Observer
interface Observer {
    void update(String message);
}

class CustomerObserver implements Observer {
    public void update(String message) {
        System.out.println("Customer Notification: " + message);
    }
}

// Command
interface Command {
    void execute();
}

class PaymentCommand implements Command {
    public void execute() {
        System.out.println("Payment command executed");
    }
}

// Chain of Responsibility
class Validator {
    Validator next;

    Validator setNext(Validator next) {
        this.next = next;
        return next;
    }

    boolean check(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount");
            return false;
        }

        if (next != null)
            return next.check(amount);

        return true;
    }
}

public class BankingApplication {
    public static void main(String[] args) {
        GatewayA gateway = new MyGatewayA();
        GatewayAAdapter adapter = new GatewayAAdapter(gateway);
        adapter.pay(500);

        Transaction transaction =
                new TransactionProxy(
                    new LoggingDecorator(
                        new SecurityDecorator(
                            new BasicTransaction())));

        transaction.execute();

        AccountGroup group = new AccountGroup();
        group.add(new SavingsAccount());
        group.add(new SavingsAccount());
        group.showBalance();

        Validation validation = new NormalValidation();
        System.out.println("Valid: " + validation.validate(500));

        Observer customer = new CustomerObserver();
        customer.update("Payment successful");

        Command command = new PaymentCommand();
        command.execute();

        Validator first = new Validator();
        Validator second = new Validator();
        first.setNext(second);

        System.out.println("Chain result: " + first.check(500));
    }
}

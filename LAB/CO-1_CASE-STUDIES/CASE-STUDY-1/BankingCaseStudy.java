
import java.util.*;

class Money {
    private double amount;

    Money(double amount) {
        if (amount < 0)
            throw new IllegalArgumentException("Invalid money");
        this.amount = amount;
    }

    double getAmount() {
        return amount;
    }
}

class LedgerEntry {
    private String type;
    private double amount;
    private String description;
    private Date date;

    LedgerEntry(String type, double amount, String description) {
        this.type = type;
        this.amount = amount;
        this.description = description;
        this.date = new Date();
    }

    void display() {
        System.out.println(type + " | Rs." + amount +
                " | " + description + " | " + date);
    }
}

class BankAccount {
    private String accountNumber;
    private double balance;
    private double overdraftLimit;
    private boolean frozen;
    private boolean closed;

    private List<LedgerEntry> ledger = new ArrayList<>();

    BankAccount(String accountNumber, double balance,
                double overdraftLimit) {
        if (accountNumber == null || accountNumber.isEmpty())
            throw new IllegalArgumentException("Invalid account number");

        if (balance < 0 || overdraftLimit < 0)
            throw new IllegalArgumentException("Invalid balance");

        this.accountNumber = accountNumber;
        this.balance = balance;
        this.overdraftLimit = overdraftLimit;
    }

    public void deposit(double amount) {
        checkAmount(amount);

        if (closed)
            throw new IllegalStateException("Account closed");

        balance += amount;
        ledger.add(new LedgerEntry("DEPOSIT", amount, "Money deposited"));
    }

    public void withdraw(double amount) {
        checkAmount(amount);

        if (frozen || closed)
            throw new IllegalStateException("Account unavailable");

        if (balance - amount < -overdraftLimit)
            throw new IllegalArgumentException("Overdraft exceeded");

        balance -= amount;
        ledger.add(new LedgerEntry("WITHDRAW", amount, "Money withdrawn"));
    }

    private void checkAmount(double amount) {
        if (amount <= 0)
            throw new IllegalArgumentException("Amount must be positive");
    }

    public void freeze() {
        frozen = true;
    }

    public void unfreeze() {
        frozen = false;
    }

    public void close() {
        if (balance != 0)
            throw new IllegalStateException("Balance must be zero");
        closed = true;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public boolean isFrozen() {
        return frozen;
    }

    public boolean isClosed() {
        return closed;
    }

    public void addEntry(String type, double amount, String description) {
        ledger.add(new LedgerEntry(type, amount, description));
    }

    public void showLedger() {
        for (LedgerEntry entry : ledger)
            entry.display();
    }
}

class FundTransfer {
    public static void transfer(BankAccount from,
                                BankAccount to,
                                double amount) {
        if (amount <= 0)
            throw new IllegalArgumentException("Invalid amount");

        if (from.isFrozen() || from.isClosed() ||
            to.isFrozen() || to.isClosed())
            throw new IllegalStateException("Account unavailable");

        // Validate before changing either account.
        if (from.getBalance() - amount < 0)
            throw new IllegalArgumentException("Insufficient funds");

        // In a real banking system, use a database transaction.
        from.withdraw(amount);
        to.deposit(amount);

        from.addEntry("TRANSFER OUT", amount,
                "To " + to.getAccountNumber());

        to.addEntry("TRANSFER IN", amount,
                "From " + from.getAccountNumber());

        System.out.println("Transfer successful");
    }
}

public class BankingCaseStudy {
    public static void main(String[] args) {
        BankAccount a = new BankAccount("1001", 10000, 2000);
        BankAccount b = new BankAccount("1002", 5000, 1000);

        a.deposit(2000);
        a.withdraw(1000);

        FundTransfer.transfer(a, b, 5000);

        System.out.println("Account A: " + a.getBalance());
        System.out.println("Account B: " + b.getBalance());

        System.out.println("Account A Ledger:");
        a.showLedger();

        a.freeze();

        try {
            a.withdraw(500);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}

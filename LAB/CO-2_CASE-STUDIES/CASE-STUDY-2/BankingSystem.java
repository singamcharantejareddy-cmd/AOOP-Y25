
abstract class BankAccount {
    protected double balance;

    BankAccount(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount <= 0)
            throw new IllegalArgumentException("Invalid amount");

        balance += amount;
    }

    public abstract boolean withdraw(double amount);

    public double getBalance() {
        return balance;
    }
}

class SavingsAccount extends BankAccount {
    SavingsAccount(double balance) {
        super(balance);
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance)
            return false;

        balance -= amount;
        return true;
    }
}

class CurrentAccount extends BankAccount {
    CurrentAccount(double balance) {
        super(balance);
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance)
            return false;

        balance -= amount;
        return true;
    }
}

class FixedDepositAccount extends BankAccount {
    FixedDepositAccount(double balance) {
        super(balance);
    }

    public boolean withdraw(double amount) {
        System.out.println("Fixed deposit withdrawal not allowed");
        return false;
    }
}

public class BankingSystem {
    static void processAccount(BankAccount account) {
        account.deposit(1000);
        System.out.println("Balance: " + account.getBalance());
        System.out.println("Withdrawal: " + account.withdraw(500));
    }

    public static void main(String[] args) {
        BankAccount a1 = new SavingsAccount(5000);
        BankAccount a2 = new CurrentAccount(8000);
        BankAccount a3 = new FixedDepositAccount(10000);

        processAccount(a1);
        processAccount(a2);
        processAccount(a3);
    }
}


interface PaymentProcessor {
    /**
     * Preconditions:
     * Amount must be greater than zero.
     *
     * Postconditions:
     * Successful payment returns true.
     *
     * Invariant:
     * Payment amount must be positive.
     */
    boolean pay(double amount);
}

class CreditCardPayment implements PaymentProcessor {
    public boolean pay(double amount) {
        if (amount <= 0)
            throw new IllegalArgumentException("Invalid amount");

        System.out.println("Credit Card payment: Rs." + amount);
        return true;
    }
}

class UPIPayment implements PaymentProcessor {
    public boolean pay(double amount) {
        if (amount <= 0)
            throw new IllegalArgumentException("Invalid amount");

        System.out.println("UPI payment: Rs." + amount);
        return true;
    }
}

class NetBankingPayment implements PaymentProcessor {
    public boolean pay(double amount) {
        if (amount <= 0)
            throw new IllegalArgumentException("Invalid amount");

        System.out.println("Net Banking payment: Rs." + amount);
        return true;
    }
}

// Defective implementation
class DefectivePayment implements PaymentProcessor {
    public boolean pay(double amount) {
        System.out.println("Payment accepted");
        return true;
    }
}

// Contract testing
class PaymentContractTest {
    static void test(PaymentProcessor payment) {
        try {
            boolean result = payment.pay(100);

            if (!result)
                System.out.println("Contract failed");

            System.out.println("Valid payment test completed");

            try {
                payment.pay(-100);
                System.out.println("Invalid amount accepted!");
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid amount rejected");
            }

        } catch (Exception e) {
            System.out.println("Unexpected exception: " + e);
        }
    }
}

public class ECommercePayment {
    public static void main(String[] args) {
        PaymentProcessor p1 = new CreditCardPayment();
        PaymentProcessor p2 = new UPIPayment();
        PaymentProcessor p3 = new NetBankingPayment();
        PaymentProcessor p4 = new DefectivePayment();

        PaymentContractTest.test(p1);
        PaymentContractTest.test(p2);
        PaymentContractTest.test(p3);
        PaymentContractTest.test(p4);
    }
}

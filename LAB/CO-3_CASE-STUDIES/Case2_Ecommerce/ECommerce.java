
interface Payment {
    void pay(double amount);
}

class UpiPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using UPI");
    }
}

class CardPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using Card");
    }
}

// Factory Method
class PaymentFactory {
    public static Payment createPayment(String type) {
        if (type.equalsIgnoreCase("UPI"))
            return new UpiPayment();
        else if (type.equalsIgnoreCase("CARD"))
            return new CardPayment();
        else
            throw new IllegalArgumentException("Invalid payment");
    }
}

// Discount Strategy
interface Discount {
    double apply(double amount);
}

class NoDiscount implements Discount {
    public double apply(double amount) {
        return amount;
    }
}

class FestivalDiscount implements Discount {
    public double apply(double amount) {
        return amount * 0.90;
    }
}

// Builder Pattern
class Order {
    String product;
    int quantity;
    double price;

    private Order(Builder b) {
        product = b.product;
        quantity = b.quantity;
        price = b.price;
    }

    static class Builder {
        String product;
        int quantity;
        double price;

        Builder setProduct(String product) {
            this.product = product;
            return this;
        }

        Builder setQuantity(int quantity) {
            this.quantity = quantity;
            return this;
        }

        Builder setPrice(double price) {
            this.price = price;
            return this;
        }

        Order build() {
            return new Order(this);
        }
    }
}

public class ECommerce {
    public static void main(String[] args) {
        Order order = new Order.Builder()
                .setProduct("Laptop")
                .setQuantity(1)
                .setPrice(50000)
                .build();

        Discount discount = new FestivalDiscount();
        double total = discount.apply(order.price * order.quantity);

        Payment payment = PaymentFactory.createPayment("UPI");

        System.out.println("Product: " + order.product);
        System.out.println("Total: Rs." + total);

        payment.pay(total);
    }
}

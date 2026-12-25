public class Task5 {

    public static void main(String[] args) {

        Payment creditCard = new CreditCardPayment();

        PaymentProcessor processor1 =
            new PaymentProcessor(creditCard);

        processor1.makePayment(1000);

        Payment paypal = new PayPalPayment();

        PaymentProcessor processor2 =
            new PaymentProcessor(paypal);

        processor2.makePayment(2000);

        Payment esewa = new Esewa();

        PaymentProcessor processor3 =
            new PaymentProcessor(esewa);

        processor3.makePayment(1500);

        Payment khalti = new Khalti();

        PaymentProcessor processor4 =
            new PaymentProcessor(khalti);

        processor4.makePayment(500);
    }
}
// Payment interface
interface Payment {
    void transferAmount(double amount);
}

// Credit Card Payment
class CreditCardPayment implements Payment {

    public void transferAmount(double amount) {
        System.out.println(
            "Transferred Rs. " + amount + " using Credit Card"
        );
    }
}

// PayPal Payment
class PayPalPayment implements Payment {

    public void transferAmount(double amount) {
        System.out.println(
            "Transferred Rs. " + amount + " using PayPal"
        );
    }
}

// Esewa Payment
class Esewa implements Payment {

    public void transferAmount(double amount) {
        System.out.println(
            "Transferred Rs. " + amount + " using Esewa"
        );
    }
}

// Khalti Payment
class Khalti implements Payment {

    public void transferAmount(double amount) {
        System.out.println(
            "Transferred Rs. " + amount + " using Khalti"
        );
    }
}

// Payment Processing Class
class PaymentProcessor {

    private Payment payment;

    public PaymentProcessor(Payment payment) {
        this.payment = payment;
    }

    public void makePayment(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Amount must be positive"
            );
        }

        payment.transferAmount(amount);
    }
}


package example.patterns.com;

public class StripePaymentGateway {
    public void makePayment(double amount) {
        System.out.println("Processing payment via Stripe: " + amount);
    }
}
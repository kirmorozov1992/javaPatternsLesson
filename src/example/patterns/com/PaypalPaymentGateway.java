package example.patterns.com;

public class PaypalPaymentGateway {
    public void sendPayment(double amount) {
        System.out.println("Processing payment via PayPal: " + amount);
    }
}
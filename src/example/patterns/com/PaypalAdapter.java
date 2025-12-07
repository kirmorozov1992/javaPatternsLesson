package example.patterns.com;

public class PaypalAdapter implements PaymentGateway {

    private final PaypalPaymentGateway paypal;

    public PaypalAdapter(PaypalPaymentGateway paypal) {
        this.paypal = paypal;
    }

    @Override
    public void processPayment(double amount) {
        paypal.sendPayment(amount);
    }
}

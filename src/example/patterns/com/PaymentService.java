package example.patterns.com;

public class PaymentService {

    public void processOrder(PaymentGateway paymentGateway, double amount) {
        paymentGateway.processPayment(amount);
    }

}

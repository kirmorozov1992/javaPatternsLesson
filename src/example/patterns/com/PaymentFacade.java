package example.patterns.com;

public class PaymentFacade {

    private final PaymentService paymentService;
    private final PaymentGateway paypalGateway;
    private final PaymentGateway stripeGateway;

    public PaymentFacade() {
        this.paymentService = new PaymentService();
        this.paypalGateway = new PaypalAdapter(new PaypalPaymentGateway());
        this.stripeGateway = new StripeAdapter(new StripePaymentGateway());
    }

    public void payWithPaypal(double amount) {
        paymentService.processOrder(paypalGateway, amount);
    }

    public void payWithStripe(double amount) {
        paymentService.processOrder(stripeGateway, amount);
    }
}

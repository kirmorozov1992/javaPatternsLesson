package example.patterns.com;

public class Main {
    
    public static void main(String[] args) {
        
        PaymentFacade paymentFacade = new PaymentFacade();

        paymentFacade.payWithPaypal(100.0);
        paymentFacade.payWithStripe(150.0);

    }

}

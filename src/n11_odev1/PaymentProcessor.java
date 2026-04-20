package n11_odev1;


public class PaymentProcessor {

 public void processPayment(PaymentMethod paymentMethod, double amount) {
     paymentMethod.pay(amount);
 }
 
 
}
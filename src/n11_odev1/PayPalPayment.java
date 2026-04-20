package n11_odev1;


public class PayPalPayment implements PaymentMethod {

 private String email;

 public PayPalPayment(String email) {
     this.email = email;
 }

 @Override
 public void pay(double amount) {
     System.out.println(amount + " TL PayPal ile ödendi");
     System.out.println("PayPal Hesap: " + email);
 }
}
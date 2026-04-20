package n11_odev1;


public class Main {
 public static void main(String[] args) {
     PaymentProcessor processor = new PaymentProcessor();

     PaymentMethod creditCardPayment = new CreditCardPayment("1234567812345678", "Ata Bas");
     PaymentMethod paypalPayment = new PayPalPayment("ata@example.com");

     System.out.println("=== Kredi Kartı Ödeme ===");
     processor.processPayment(creditCardPayment, 250.0);

     System.out.println();

     System.out.println("=== PayPal Ödeme ===");
     processor.processPayment(paypalPayment, 500.0);
 }
}
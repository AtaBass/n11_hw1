package n11_odev1;

public class CreditCardPayment implements PaymentMethod {

    private String cardNumber;
    private String cardHolderName;

    public CreditCardPayment(String cardNumber, String cardHolderName) {
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
    }

    @Override
    public void pay(double amount) {
        System.out.println(amount + " TL kredi kartı ile ödendi");
        System.out.println("Kart Sahibi: " + cardHolderName);
        System.out.println("Kart No: **** **** **** " + cardNumber.substring(cardNumber.length() - 4));
    }
}
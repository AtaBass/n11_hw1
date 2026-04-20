# n11_hw1

1. Single Responsibility Principle
Her sınıfın tek görevi var:

PaymentMethod -> ödeme davranışını tanımlar
CreditCardPayment -> kredi kartı ödeme işlemini yapar
PayPalPayment -> PayPal ödeme işlemini yapar
PaymentProcessor -> ödeme sürecini yönetir

Bir sınıf hem kart doğrulama, hem loglama, hem ödeme seçimi, hem çıktı üretimi yapmıyor.



2. Open/Closed Principle

Yeni ödeme yöntemi eklemek için mevcut kodu değiştirmiyoruz.
Mesela ApplePayPayment eklemek istersek:

public class ApplePayPayment implements PaymentMethod {

    private String deviceAccount;

    public ApplePayPayment(String deviceAccount) {
        this.deviceAccount = deviceAccount;
    }

    @Override
    public void pay(double amount) {
        System.out.println(amount + " TL Apple Pay ile ödendi.");
        System.out.println("Cihaz Hesabı: " + deviceAccount);
    }
}

Sonra sadece kullanırız:
PaymentMethod applePayPayment = new ApplePayPayment("iphone-user-01");
processor.processPayment(applePayPayment, 300.0);





3. Dependency Inversion Principle

PaymentProcessor, CreditCardPayment ya da PayPalPayment gibi somut sınıflara bağlı değil.

Şuna bağlı: PaymentMethod (Yani interface bağlı)

--Özetle:Bu problemi çözerken ödeme yöntemlerini ortak bir PaymentMethod arayüzü altında topladım.Mevcut kredi kartı yöntemini bu yapıya uyarlayıp yeni ödeme yöntemi olarak PayPal ekledim. Böylece sistem mevcut kod yapısı bozulmadan genişletilebilir hale geldi.Her ödeme sınıfı yalnızca kendi ödeme davranışından sorumlu olduğu için SRP sağlandı. yeni ödeme türleri eklenirken mevcut sınıflar değiştirilmediği için de OCP korunmuş oldu


public class CardPaymentSystem implements PaymentSystem{
    int cardNum;

    CardPaymentSystem(int cardNum) {
        this.cardNum = cardNum;
    }

    public void pay(int amount) {
        System.out.printf("Произведено списание %d руб.\n", amount);
        System.out.printf("Номер карты: %d.\n", cardNum);
    }

    public String getName() {
        return "Оплата картой";
    }
}

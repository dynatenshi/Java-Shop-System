public class CashPaymentSystem implements PaymentSystem{
    public void pay(int amount) {
        System.out.printf("Оплачено %d руб. наличными.\n", amount);
    }

    public String getName() {
        return "Оплата наличкой";
    }
}

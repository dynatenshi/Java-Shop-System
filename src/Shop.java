import java.util.ArrayList;

public class Shop {
    ArrayList<PaymentSystem> paymentSystems = new ArrayList<PaymentSystem>();

    Shop() {};
    Shop(PaymentSystem paymentSystem) {
        this.paymentSystems.add(paymentSystem);
    }

    public void addNewPaymentMethods(PaymentSystem... paymentMethod) {
        for (PaymentSystem pS : paymentMethod) {
            this.paymentSystems.add(pS);
        }
    }

    public void displayPayMethods() {
        System.out.println(getPayMethodsIntroString());
        for (int i = 0; i < getPaySystemsSize(); i++) {
            System.out.printf("%d. %s\n", i+1, paymentSystems.get(i).getName());
        }
    }

    private boolean paymentSystemsIsEmpty() {
        return paymentSystems.isEmpty();
    }

    public int getPaySystemsSize() {
        return paymentSystems.size();
    }

    private String getPayMethodsIntroString() {
        return paymentSystemsIsEmpty() ? "Нет доступных методов оплаты." : "Доступные методы оплаты: ";
    }

    public void executePayment(int paymentOption, int amount) {
        try {
            if (paymentOption <= 0 || paymentOption > getPaySystemsSize())
                throw new Exception("Некорректный номер варианта оплаты.");
            else if (amount < 0)
                throw new Exception("Сумма оплаты не может быть отрицательной.");

            paymentSystems.get(paymentOption-1).pay(amount);
        }
        catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }
}

import java.util.Scanner;

public class ShopSystem {
    static Shop shop = new Shop();
    static boolean programExit = false;

    public static void main(String[] args) {
        printLineBreak();
        System.out.println("///Добро пожаловать в систему магазина///");
        System.out.println("Для получения списка команд введите .help");
        printLineBreak();

        do {
            System.out.print("Введите команду: ");
            checkValidInput(getInput());
        } while(!programExit);

        System.out.println("///Работа приложения завершена///");
    }

    public static String getInput() {
        Scanner in = new Scanner(System.in);
        String input = in.nextLine();
        return input;
    }

    private static void printHelpList() {
        printLineBreak();
        System.out.println(".help - список команд");
        System.out.println(".exit - выход из программы");
        System.out.println(".pay - оплата");
        System.out.println(".add - добавить новый метод оплаты");
        System.out.println(".display - список доступных методов оплаты");
        printLineBreak();
    }

    private static void printAddHelp() {
        printLineBreak();
        System.out.println("Для добавления метода оплаты введите его название");
        System.out.println("///Доступные опции///");
        System.out.println("карта");
        System.out.println("наличка");
        printLineBreak();
    }

    private static void printPayHelp() {
        System.out.println("Для оплаты введи команту в формате: .pay %номер_метода%");
    }

    private static void checkValidInput(String option) {
        String[] options = option.split(" ");
        switch (options[0]) {
            case ".help" -> printHelpList();
            case ".exit" -> {
                System.out.println("Выход из приложения...");
                programExit = true;
            }
            case ".display" -> shop.displayPayMethods();
            case ".add" -> {
                if (options.length != 2) printAddHelp();
                else checkAddOption(options[1]);
            }
            case ".pay" -> {
                if (options.length != 2) printPayHelp();
                else checkPayOption(options[1]);
            }
            default -> System.out.println("Неизвестная команда");
        }
    }

    private static void checkAddOption(String method) {
        if (method.equals("карта")) {
            System.out.print("Введите номер карты (длина 8): ");
            String cardNum = getInput();
            int cardNumInt = 0;
            try {
                cardNumInt = Integer.parseInt(cardNum);
            } catch(Exception e) {
                System.out.println("Неккоректный ввод. Отмена операции");
                return;
            }
            if (cardNum.length() < 8 || cardNumInt == 0){
                System.out.println("Неккоректный ввод. Отмена операции");
                return;
            }
            shop.addNewPaymentMethods(createNewPaymentMethod(2, cardNumInt));
        } else if (method.equals("наличка")) {
            shop.addNewPaymentMethods(createNewPaymentMethod(1));
        }

        System.out.println("Метод успешно добавлен!");
        printLineBreak();
    }

    private static void checkPayOption(String method) {
        int methodNum = Integer.parseInt(method);

        if (methodNum <= 0 || methodNum > shop.getPaySystemsSize()){
            System.out.println("Некорректный номер метода. Отмена операции");
            return;
        }

        System.out.print("Введите сумму оплаты: ");
        int amount = Integer.parseInt(getInput());
        shop.executePayment(methodNum, amount);
    }

    public static PaymentSystem createNewPaymentMethod(int option, int cardNum) {
        PaymentSystem paymentMethod = null;

        if (option <= 0) option = 1;

        switch(option) {
            case 1:
                paymentMethod = new CashPaymentSystem();
                break;
            case 2:
                paymentMethod = new CardPaymentSystem(cardNum);
                break;
        }

        return paymentMethod;
    }

    public static PaymentSystem createNewPaymentMethod(int option) {
        return createNewPaymentMethod(option, 0000000);
    }

    public static void printLineBreak() {
        System.out.println("------------------------------");
    }
}
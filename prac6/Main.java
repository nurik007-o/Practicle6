package prac6;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. STRATEGY ТЕСТ [cite: 14, 17]
        System.out.println("=== Strategy Pattern ===");
        PaymentContext payment = new PaymentContext();
        System.out.println("Төлем түрін таңдаңыз (1-Карта, 2-PayPal, 3-Крипто):");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1: payment.setStrategy(new CreditCardPayment()); break;
            case 2: payment.setStrategy(new PayPalPayment()); break;
            case 3: payment.setStrategy(new CryptoPayment()); break;
            default: System.out.println("Қате таңдау");
        }
        payment.executePayment(5000.0);

        System.out.println("\n--- Observer Pattern ---");

        // 2. OBSERVER ТЕСТ [cite: 32, 35]
        CurrencyExchange exchange = new CurrencyExchange();
        exchange.registerObserver(new MobileApp());
        exchange.registerObserver(new BankOffice());
        exchange.registerObserver(new NewsAgency());

        System.out.print("Жаңа курсты енгізіңіз: ");
        double newRate = scanner.nextDouble();
        exchange.setRate(newRate);
    }
}
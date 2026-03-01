package prac6;

interface IPaymentStrategy {
    void pay(double amount);
}

// Банк картасы стратегиясы [cite: 12, 16]
class CreditCardPayment implements IPaymentStrategy {
    public void pay(double amount) {
        System.out.println("Банк картасымен " + amount + " тг төленді.");
    }
}

// PayPal стратегиясы [cite: 12, 16]
class PayPalPayment implements IPaymentStrategy {
    public void pay(double amount) {
        System.out.println("PayPal арқылы " + amount + " тг төленді.");
    }
}

// Криптовалюта стратегиясы [cite: 12, 16]
class CryptoPayment implements IPaymentStrategy {
    public void pay(double amount) {
        System.out.println("Криптовалютамен " + amount + " тг төленді.");
    }
}

// Төлем контексті [cite: 13]
class PaymentContext {
    private IPaymentStrategy strategy;
    public void setStrategy(IPaymentStrategy strategy) { this.strategy = strategy; }
    public void executePayment(double amount) {
        if (strategy != null) strategy.pay(amount);
    }
}
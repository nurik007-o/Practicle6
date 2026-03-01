package prac6;

import java.util.ArrayList;
import java.util.List;

// Наблюдатель интерфейсі [cite: 28]
interface IObserver {
    void update(double rate);
}

// Субъект интерфейсі [cite: 29]
interface ISubject {
    void registerObserver(IObserver observer);
    void removeObserver(IObserver observer);
    void notifyObservers();
}

// Валюта биржасы (Субъект) [cite: 30]
class CurrencyExchange implements ISubject {
    private List<IObserver> observers = new ArrayList<>();
    private double dollarRate;

    public void setRate(double rate) {
        this.dollarRate = rate;
        notifyObservers(); // Жаңарту туралы хабарлау [cite: 24, 36]
    }

    public void registerObserver(IObserver observer) { observers.add(observer); }
    public void removeObserver(IObserver observer) { observers.remove(observer); }

    public void notifyObservers() {
        for (IObserver obs : observers) {
            obs.update(dollarRate);
        }
    }
}

// Нақты бақылаушылар (Минимум 3 түрі) [cite: 31, 34]
class MobileApp implements IObserver {
    public void update(double rate) { System.out.println("[App] Жаңа курс: " + rate); }
}

class BankOffice implements IObserver {
    public void update(double rate) { System.out.println("[Bank] Курс өзгерді: " + rate); }
}

class NewsAgency implements IObserver {
    public void update(double rate) { System.out.println("[News] Шұғыл хабар: Доллар - " + rate); }
}
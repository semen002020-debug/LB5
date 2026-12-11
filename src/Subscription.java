public abstract class Subscription {
    private final String name;
    private final int basePrice;  // long

    public Subscription(String name, int basePrice) {
        this.name = name;
        this.basePrice = basePrice*100;
    }

    public String getName() { return name; }
    public double getBasePrice() { return (basePrice/100); }

    // Абстрактный метод расчета
    public abstract double monthlyCost();

    @Override
    public String toString() {
        return String.format("%s (Базовая цена: %.2f, Итоговая стоимость: %.2f)",
                name, getBasePrice(), monthlyCost());
    }
}

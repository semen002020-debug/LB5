public class SubscriptionService {
    private final Subscription[] subscriptions;

    public SubscriptionService(Subscription[] subscriptions) {
        this.subscriptions = subscriptions;
    }

    // Полиморфный агрегированный расчет суммы напрямую через метод классов
    public double calculateTotalCost() {
        double total = 0;
        for (Subscription sub : subscriptions) {
            total += sub.monthlyCost();
        }
        return total;
    }

    // Метод, использующий переданную стратегию Calculation
    public double calculateWithStrategy(Calculation strategy) {
        double total = 0;
        for (Subscription sub : subscriptions) {
            total += strategy.calculate(sub); // Вызов переданной реализации
        }
        return total;
    }

    // Отбор и печать по критерию Selection
    public void printFiltered(Selection criteria) {
        for (Subscription sub : subscriptions) {
            if (criteria.test(sub)) {
                System.out.println(" - " + sub);
            }
        }
    }

    // Метод без параметров для вызова через Runnable
    public void printReport() {
        System.out.println("\n===== ОТЧЕТ ПО ПОДПИСКАМ =====");
        for (Subscription sub : subscriptions) {
            System.out.println(sub);
            // Демонстрация работы с интерфейсными типами и default-метода
            if (sub instanceof Renewable) {
                ((Renewable) sub).autoRenewInfo();
            }
        }
        System.out.printf("Общая стоимость (прямой расчет): %.2f\n", calculateTotalCost());
        System.out.println("=============================\n");
    }
}
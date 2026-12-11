public class Main {
    public static void main(String[] args) {
        // Подготовка тестовых данных
        Subscription[] list = new Subscription[] {
                new MusicSubscription("Яндекс Музыка Плюс", 300, true),   // 300 * 1.5 = 450
                new VideoSubscription("Кинопоиск 4K", 400, 2160),         // 400 + 200 = 600
                new CloudSubscription("Google Drive 200GB", 150, 200)     // 150 + (100 * 2) = 350
        };

        SubscriptionService service = new SubscriptionService(list);

        // --- Задание с Runnable ---
        Runnable report = service::printReport;
        report.run();

        // --- Задание 2: Реализации Calculation (Анонимный класс vs Лямбда) ---
        // 1. Анонимный класс
        Calculation anonCalc = new Calculation() {
            @Override
            public double calculate(Subscription subscription) {
                return subscription.monthlyCost();
            }
        };

        // 2. Лямбда-выражение
        Calculation lambdaCalc = Subscription::monthlyCost;// sub объект Subscription, java поняла тип из контекста интерфейса Calculation, -> разделяет аргументы и тело функции, return нет т.к. одна строчка

        double sumAnon = service.calculateWithStrategy(anonCalc);
        double sumLambda = service.calculateWithStrategy(lambdaCalc);

        System.out.println("Результаты применения Calculation:");
        System.out.printf(" Сумма (анонимный класс): %.2f\n", sumAnon);
        System.out.printf(" Сумма (лямбда):          %.2f\n", sumLambda);
        System.out.println("Совпадение сумм: " + (sumAnon == sumLambda));
        System.out.println();

        // --- Задание 3: Отбор объектов с помощью Selection ---
        System.out.println("Отбор по порогам стоимости:");

        // Первый порог (effectively final)
        double threshold1 = 400.0;
        Selection heavySub = sub -> sub.monthlyCost() > threshold1;
        System.out.println("Подписки дороже " + threshold1 + ":");
        service.printFiltered(heavySub);

        // Второй порог (effectively final)
        double threshold2 = 500.0;
        Selection premiumSub = sub -> sub.monthlyCost() > threshold2;
        System.out.println("Подписки дороже " + threshold2 + ":");
        service.printFiltered(premiumSub);
    }
}

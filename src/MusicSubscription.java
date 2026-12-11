public class MusicSubscription extends Subscription implements Renewable {
    private final boolean hasFamilySharing;

    public MusicSubscription(String name, int basePrice, boolean hasFamilySharing) {
        super(name, basePrice);
        this.hasFamilySharing = hasFamilySharing;
    }

    @Override
    public double monthlyCost() {
        // Семейный доступ добавляет 50% к стоимости
        return hasFamilySharing ? getBasePrice() * 1.5 : getBasePrice();
    }

    @Override
    public void renew() {
        System.out.println("Музыкальная подписка " + getName() + " продлена.");
    }
}

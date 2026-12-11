public class CloudSubscription extends Subscription implements Pausable {
    private final int gigabytes;

    public CloudSubscription(String name, int basePrice, int gigabytes) {
        super(name, basePrice);
        this.gigabytes = gigabytes;
    }

    @Override
    public double monthlyCost() {
        // Цена зависит от объема хранилища (2 рубля за каждый ГБ свыше 100 ГБ)
        int extraGb = Math.max(0, gigabytes - 100);
        return getBasePrice() + (extraGb * 2.0);
    }

    @Override
    public void pause() {
        System.out.println("Облако " + getName() + " заморожено (доступ только на чтение).");
    }

    @Override
    public void resume() {
        System.out.println("Облако " + getName() + " разморожено.");
    }
}

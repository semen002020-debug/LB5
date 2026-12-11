public class VideoSubscription extends Subscription implements Pausable, Renewable {
    private final int maxResolution; // 1080, 2160 (4K) и т.д.

    public VideoSubscription(String name, int basePrice, int maxResolution) {
        super(name, basePrice);
        this.maxResolution = maxResolution;
    }

    @Override
    public double monthlyCost() {
        // Доплата за 4K разрешение
        return maxResolution > 1080 ? getBasePrice() + 200.0 : getBasePrice();
    }

    @Override
    public void pause() {
        System.out.println("Видео-подписка " + getName() + " приостановлена.");
    }

    @Override
    public void resume() {
        System.out.println("Видео-подписка " + getName() + " возобновлена.");
    }

    @Override
    public void renew() {
        System.out.println("Видео-подписка " + getName() + " продлена.");
    }
}

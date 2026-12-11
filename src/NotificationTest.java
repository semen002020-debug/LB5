import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NotificationTest {
    private static final double PRICE_DELTA = 0.001;

    @Test
    void testMusicCost() {
        Subscription family = new MusicSubscription("Семейная подписка", 300, true);
        Subscription personal = new MusicSubscription("Обычная подписка", 300, false);

        assertEquals(450.0, family.monthlyCost(), PRICE_DELTA);
        assertEquals(300.0, personal.monthlyCost(), PRICE_DELTA);
    }

    @Test
    void testVideoCost() {
        Subscription video4k = new VideoSubscription("Кинопоиск 4K", 400, 2160);
        Subscription videoHd = new VideoSubscription("Кинопоиск HD", 400, 1080);

        assertEquals(600.0, video4k.monthlyCost(), PRICE_DELTA);
        assertEquals(400.0, videoHd.monthlyCost(), PRICE_DELTA);
    }

    @Test
    void testCloudCost() {
        Subscription cloud200 = new CloudSubscription("Google Drive 200 GB", 150, 200);
        Subscription cloud100 = new CloudSubscription("Google Drive 100 GB", 150, 100);
        Subscription cloud50 = new CloudSubscription("Google Drive 50 GB", 150, 50);

        assertEquals(350.0, cloud200.monthlyCost(), PRICE_DELTA);
        assertEquals(150.0, cloud100.monthlyCost(), PRICE_DELTA);
        assertEquals(150.0, cloud50.monthlyCost(), PRICE_DELTA);
    }

    @Test
    void testTotalCost() {
        Subscription[] subscriptions = {
                new MusicSubscription("Яндекс Музыка", 300, true),
                new VideoSubscription("Кинопоиск 4K", 400, 2160),
                new CloudSubscription("Google Drive", 150, 200)
        };
        SubscriptionService service = new SubscriptionService(subscriptions);

        assertEquals(1400.0, service.calculateTotalCost(), PRICE_DELTA);
        assertEquals(1400.0, service.calculateWithStrategy(Subscription::monthlyCost), PRICE_DELTA);
        // Эта стратегия суммирует только базовые цены всех трёх подписок.
        assertEquals(850.0, service.calculateWithStrategy(Subscription::getBasePrice), PRICE_DELTA);
    }

    @Test
    void testPriceFilter() {
        Selection expensive = sub -> sub.monthlyCost() > 400.0;
        Subscription music = new MusicSubscription("Яндекс Музыка", 300, true);
        Subscription video = new VideoSubscription("Кинопоиск HD", 400, 1080);
        Subscription cloud = new CloudSubscription("Google Drive", 150, 200);

        assertTrue(expensive.test(music), "450 больше 400");
        assertFalse(expensive.test(video), "400 равно порогу и не проходит фильтр");
        assertFalse(expensive.test(cloud), "350 меньше 400");
    }
}

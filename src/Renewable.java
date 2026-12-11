public interface Renewable {
    void renew();

    // default-метод по требованию задания
    default void autoRenewInfo() {
        System.out.println("[Renewable] По умолчанию автопродление включено каждый месяц.");
    }
}

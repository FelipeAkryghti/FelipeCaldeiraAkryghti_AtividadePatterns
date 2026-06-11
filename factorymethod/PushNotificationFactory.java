package factorymethod;

/**
 * Concrete Creator (Criador Concreto) do padrao Factory Method.
 */
public class PushNotificationFactory extends NotificationFactory {
    @Override
    public Notification createNotification() {
        return new PushNotification();
    }
}

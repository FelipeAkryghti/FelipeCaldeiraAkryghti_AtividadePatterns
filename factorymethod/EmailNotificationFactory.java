package factorymethod;

/**
 * Concrete Creator (Criador Concreto) do padrao Factory Method.
 */
public class EmailNotificationFactory extends NotificationFactory {
    @Override
    public Notification createNotification() {
        return new EmailNotification();
    }
}

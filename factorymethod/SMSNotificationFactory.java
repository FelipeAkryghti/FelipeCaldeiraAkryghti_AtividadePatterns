package factorymethod;

/**
 * Concrete Creator (Criador Concreto) do padrao Factory Method.
 */
public class SMSNotificationFactory extends NotificationFactory {
    @Override
    public Notification createNotification() {
        return new SMSNotification();
    }
}

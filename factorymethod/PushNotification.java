package factorymethod;

/**
 * Concrete Product (Produto Concreto) do padrao Factory Method.
 */
public class PushNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("PushFactory enviando: \"" + message + "\"");
    }
}

package factorymethod;

/**
 * Concrete Product (Produto Concreto) do padrao Factory Method.
 */
public class SMSNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("SMSFactory enviando: \"" + message + "\"");
    }
}

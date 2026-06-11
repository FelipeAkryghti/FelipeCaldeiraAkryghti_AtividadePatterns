package factorymethod;

/**
 * Concrete Product (Produto Concreto) do padrao Factory Method.
 */
public class EmailNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("EmailFactory enviando: \"" + message + "\"");
    }
}

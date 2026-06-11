package factorymethod;

/**
 * Cliente do padrao Factory Method.
 * Depende apenas da abstracao {@link NotificationFactory}, sem instanciar
 * diretamente as notificacoes concretas.
 */
public class NotificationService {

    // Encapsulamento: a factory e mantida privada e final.
    private final NotificationFactory factory;

    public NotificationService(NotificationFactory factory) {
        this.factory = factory;
    }

    public void sendNotification(String message) {
        // 1. Cria a notificacao usando a factory (Factory Method em acao).
        Notification notification = factory.createNotification();
        // 2. Envia a mensagem (polimorfismo: nao se sabe o tipo concreto aqui).
        notification.send(message);
    }
}

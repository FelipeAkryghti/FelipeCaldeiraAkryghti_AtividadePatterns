package factorymethod;

/**
 * Creator (Criador) do padrao Factory Method.
 * Declara o metodo-fabrica abstrato {@link #createNotification()} que as
 * subclasses concretas implementam para decidir qual produto instanciar.
 */
public abstract class NotificationFactory {

    /**
     * Factory Method: cada factory concreta retorna sua implementacao.
     */
    public abstract Notification createNotification();
}

package factorymethod;

/**
 * Product (Produto) do padrao Factory Method.
 * Interface comum a todas as notificacoes. O codigo cliente depende apenas
 * desta abstracao, permitindo polimorfismo.
 */
public interface Notification {
    void send(String message);
}

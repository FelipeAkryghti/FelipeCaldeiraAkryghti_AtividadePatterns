package strategy;

/**
 * Context (Contexto) do padrao Strategy.
 * Mantem uma referencia para uma {@link DiscountStrategy} e delega a ela o
 * calculo do total, permitindo trocar o algoritmo em tempo de execucao.
 */
public class Cart {

    // Encapsulamento: atributos privados.
    private double subtotal;
    private DiscountStrategy strategy;

    public Cart(double subtotal, DiscountStrategy strategy) {
        this.subtotal = subtotal;
        this.strategy = strategy;
    }

    /**
     * Permite trocar a estrategia de desconto em tempo de execucao.
     */
    public void setDiscountStrategy(DiscountStrategy strategy) {
        this.strategy = strategy;
    }

    public double total() {
        // Delega o calculo a estrategia atual.
        return strategy.apply(subtotal);
    }
}

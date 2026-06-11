package strategy;

/**
 * Concrete Strategy (Estrategia Concreta): nenhum desconto.
 */
public class NoDiscount implements DiscountStrategy {
    @Override
    public double apply(double subtotal) {
        return subtotal;
    }
}

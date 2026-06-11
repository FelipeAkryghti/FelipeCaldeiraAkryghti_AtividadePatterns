package strategy;

/**
 * Concrete Strategy (Estrategia Concreta): desconto percentual.
 */
public class PercentageDiscount implements DiscountStrategy {

    // Encapsulamento: percentual de desconto privado e final.
    private final double percent;

    public PercentageDiscount(double percent) {
        this.percent = percent;
    }

    @Override
    public double apply(double subtotal) {
        return subtotal * (1 - percent / 100);
    }
}

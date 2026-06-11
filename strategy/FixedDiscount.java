package strategy;

/**
 * Concrete Strategy (Estrategia Concreta): desconto de valor fixo.
 */
public class FixedDiscount implements DiscountStrategy {

    // Encapsulamento: valor do desconto privado e final.
    private final double amount;

    public FixedDiscount(double amount) {
        this.amount = amount;
    }

    @Override
    public double apply(double subtotal) {
        double result = subtotal - amount;
        // Nunca permitir resultado negativo: minimo 0.
        return Math.max(result, 0);
    }
}

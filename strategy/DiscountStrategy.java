package strategy;

/**
 * Strategy (Estrategia) do padrao Strategy.
 * Define o contrato para os diferentes algoritmos de desconto.
 */
public interface DiscountStrategy {
    double apply(double subtotal);
}

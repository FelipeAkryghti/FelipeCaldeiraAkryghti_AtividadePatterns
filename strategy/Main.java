package strategy;

/**
 * Demonstracao do padrao Strategy.
 *
 * Para compilar e executar (a partir da raiz do repositorio):
 *   javac strategy/*.java
 *   java strategy.Main
 *
 * Saida esperada:
 *   Total (sem desconto): 200.0
 *   Total (10%): 180.0
 *   Total (-20): 180.0
 */
public class Main {
    public static void main(String[] args) {
        // 1. Carrinho criado sem desconto.
        Cart cart = new Cart(200, new NoDiscount());
        System.out.println("Total (sem desconto): " + cart.total());

        // 2. Troca para desconto de 10% em tempo de execucao.
        cart.setDiscountStrategy(new PercentageDiscount(10));
        System.out.println("Total (10%): " + cart.total());

        // 3. Troca para desconto fixo de 20 em tempo de execucao.
        cart.setDiscountStrategy(new FixedDiscount(20));
        System.out.println("Total (-20): " + cart.total());
    }
}

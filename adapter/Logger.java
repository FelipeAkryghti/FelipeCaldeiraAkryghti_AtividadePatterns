package adapter;

/**
 * Target (Alvo) do padrao Adapter.
 * Interface que o sistema novo espera utilizar.
 */
public interface Logger {
    void info(String message);
    void error(String message);
}

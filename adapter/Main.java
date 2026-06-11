package adapter;

/**
 * Demonstracao do padrao Adapter.
 *
 * Para compilar e executar (a partir da raiz do repositorio):
 *   javac adapter/*.java
 *   java adapter.Main
 *
 * Saida esperada:
 *   [INFO] Iniciando aplicacao
 *   [ERROR] Falha ao conectar no banco
 */
public class Main {
    public static void main(String[] args) {
        LegacyLogger legacy = new LegacyLogger();
        // O Adapter faz o LegacyLogger se comportar como um Logger.
        Logger logger = new LegacyLoggerAdapter(legacy);
        Application app = new Application(logger);
        app.run();
    }
}

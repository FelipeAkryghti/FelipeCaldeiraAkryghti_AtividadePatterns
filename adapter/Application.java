package adapter;

/**
 * Cliente do padrao Adapter.
 * Depende apenas da interface {@link Logger}; nao conhece o LegacyLogger.
 */
public class Application {

    // Encapsulamento: depende somente da abstracao Logger.
    private final Logger logger;

    public Application(Logger logger) {
        this.logger = logger;
    }

    public void run() {
        logger.info("Iniciando aplicacao");
        logger.error("Falha ao conectar no banco");
    }
}

package adapter;

/**
 * Adapter (Adaptador) do padrao Adapter.
 * Implementa a interface {@link Logger} esperada pelo sistema novo e traduz
 * as chamadas para o {@link LegacyLogger} legado.
 */
public class LegacyLoggerAdapter implements Logger {

    // Encapsulamento: referencia ao objeto adaptado, privada e final.
    private final LegacyLogger legacy;

    public LegacyLoggerAdapter(LegacyLogger legacy) {
        this.legacy = legacy;
    }

    @Override
    public void info(String message) {
        // Traduz a chamada da interface nova para a API legada.
        legacy.log("INFO", message);
    }

    @Override
    public void error(String message) {
        // Traduz a chamada da interface nova para a API legada.
        legacy.log("ERROR", message);
    }
}

package adapter;

/**
 * Adaptee (Adaptado) do padrao Adapter.
 * Biblioteca legada com interface incompativel. NAO deve ser alterada.
 */
public class LegacyLogger {
    public void log(String level, String text) {
        System.out.println("[" + level + "] " + text);
    }
}

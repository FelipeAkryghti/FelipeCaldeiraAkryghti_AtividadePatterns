package factorymethod;

/**
 * Demonstracao do padrao Factory Method.
 *
 * Para compilar e executar (a partir da raiz do repositorio):
 *   javac factorymethod/*.java
 *   java factorymethod.Main
 */
public class Main {
    public static void main(String[] args) {
        String message = "Bem-vindo ao sistema!";

        // Cada NotificationService recebe uma factory diferente.
        // O codigo cliente nao instancia as notificacoes diretamente.
        NotificationService emailService = new NotificationService(new EmailNotificationFactory());
        NotificationService smsService = new NotificationService(new SMSNotificationFactory());
        NotificationService pushService = new NotificationService(new PushNotificationFactory());

        // Polimorfismo: o mesmo metodo sendNotification gera comportamentos distintos.
        emailService.sendNotification(message);
        smsService.sendNotification(message);
        pushService.sendNotification(message);
    }
}

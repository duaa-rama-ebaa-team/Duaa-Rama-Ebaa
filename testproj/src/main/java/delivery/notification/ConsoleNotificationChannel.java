    
package delivery.notification;

/**
 * Development channel that prints notifications to the console.
 */
public class ConsoleNotificationChannel implements NotificationChannel {
    @Override
    public void sendNotification(String recipient, String subject, String message) {
        System.out.println("----- NOTIFICATION -----");
        System.out.println("To: " + recipient);
        System.out.println("Subject: " + subject);
        System.out.println(message);
        System.out.println("-----------------------");
    }
}

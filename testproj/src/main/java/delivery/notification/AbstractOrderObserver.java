
package delivery.notification;

/**
 * Shared notification formatting and delivery behavior for order observers.
 */
abstract class AbstractOrderObserver implements NotificationObserver {
    private final String recipient;
    private final NotificationChannel channel;

    AbstractOrderObserver(String recipient, NotificationChannel channel) {
        if (recipient == null || recipient.trim().isEmpty() || channel == null) {
            throw new IllegalArgumentException("Recipient and channel are required.");
        }
        this.recipient = recipient;
        this.channel = channel;
    }

    protected void send(String subject, String message) {
        channel.sendNotification(recipient, subject, message);
    }

    protected String getRecipient() {
        return recipient;
    }
}

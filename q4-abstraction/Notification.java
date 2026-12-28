// Name: Yasmin Jaafar
// Student ID: 22433093
// Question: 4 - Abstraction

import java.util.Locale;

public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return "Failed to send " + getChannel() + " notification: Invalid recipient";
        }
        
        String text = message == null ? "" : message;
        String preview = text.length() > 30? text.substring(0, 30)+ "..." : text;

        return String.format(Locale.ROOT, " %s to %s: \"%s\", Cost: GHS %.2f", getChannel(), recipient, preview, getCost());
    }
}
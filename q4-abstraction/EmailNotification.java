// Name: Yasmin Jaafar
// Student ID: 22433093
// Question: 4 - Abstraction

public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String recipient = getRecipient();
        if (recipient == null) {
            return false;
        }

        int atIndex = recipient.indexOf('@');
        return atIndex >= 0 && recipient.indexOf('.', atIndex + 1) > atIndex;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}
// Name: Yasmin Jaafar
// Student ID: 22433093
// Question: 4 - Abstraction

public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        String recipient = getRecipient();
        return recipient != null && recipient.matches("0[0-9]{9}");
    }

    @Override
    public double getCost() {
        String message = getMessage();
        int length = message == null ? 0 : message.length();
        int parts = (length + 159) / 160;
        return parts * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}
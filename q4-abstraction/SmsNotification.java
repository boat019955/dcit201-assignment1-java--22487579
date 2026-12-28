// Name: Emmanuel Boateng
// Student ID: 22487579 
// Question 4: Abstraction (SMS)

public class SmsNotification extends Notification implements Schedulable {

    private static final double COST_PER_PART = 0.05;
    private static final double PART_LENGTH = 160.0;

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null && getRecipient().matches("0[0-9]{9}");
    }

    // Math.ceil rounds up, so 161 characters counts as 2 parts
    @Override
    public double getCost() {
        double parts = Math.ceil(getMessage().length() / PART_LENGTH);
        return parts * COST_PER_PART;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}

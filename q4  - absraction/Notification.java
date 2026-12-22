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
            return "Invalid recipient";
        }

        String shortMsg = message;

        if (message.length() > 30) {
            shortMsg = message.substring(0, 30) + "....";
        }

        return getChannel() + " | Recipient: " + recipient + " | Message: " + shortMsg + " | Cost: " + String.format("%.2f",getCost());
    }

}

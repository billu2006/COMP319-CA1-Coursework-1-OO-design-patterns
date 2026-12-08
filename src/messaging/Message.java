package messaging;

// Data class: the text and urgency of one message.
public class Message {

    private final String text;
    private final Urgency urgency;

    public Message(String text, Urgency urgency) {
        this.text = text;
        this.urgency = urgency;
    }

    public String getText() {
        return text;
    }

    public Urgency getUrgency() {
        return urgency;
    }
}

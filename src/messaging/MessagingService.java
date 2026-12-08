package messaging;

// Facade: the single public entry point. Checks the inputs, then delegates to the
// factory (to build the chain) and the chain (to deliver the message).
public class MessagingService {

    private final ChainFactory chainFactory;

    public MessagingService() {
        this(new ChainFactory());
    }

    // package-private so outsiders can't inject their own factory
    MessagingService(ChainFactory chainFactory) {
        this.chainFactory = chainFactory;
    }

    public Response send(User user, Message message) {
        if (user == null) {
            return new Response(ResponseCode.INVALID_INPUT, "No user supplied", 0);
        }
        if (message == null) {
            return new Response(ResponseCode.INVALID_INPUT, "No message supplied", 0);
        }
        if (message.getText() == null || message.getText().isBlank()) {
            return new Response(ResponseCode.INVALID_INPUT, "Message text is empty", 0);
        }
        if (message.getUrgency() == null) {
            return new Response(ResponseCode.INVALID_INPUT, "Message has no urgency", 0);
        }

        if (!user.hasAnyContact()) {
            return new Response(ResponseCode.NO_VALID_CONTACT, "User has no contact details", 0);
        }

        MessageHandler chain = chainFactory.createChain(message.getUrgency());
        return chain.handle(user, message);
    }
}

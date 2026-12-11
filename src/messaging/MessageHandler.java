package messaging;

import java.util.Random;

//every provider inherits the fixed handle() algorithm and only says which contact detail it needs.
abstract class MessageHandler {

    private static final Random RANDOM = new Random();

    private final String providerName;
    private final int costPence;
    private final double failureRate; // 0.0 never fails, 1.0 always fails
    private MessageHandler next;

    protected MessageHandler(String providerName, int costPence, double failureRate) {
        this.providerName = providerName;
        this.costPence = costPence;
        this.failureRate = failureRate;
    }

    // returns the handler it was given so the factory can chain call a.setNext(b).setNext(c)
    MessageHandler setNext(MessageHandler next) {
        this.next = next;
        return next;
    }

    // the fixed algorithm: deliver if this provider can reach the user and the
    // attempt succeeds, otherwise pass the message on to the next link
    final Response handle(User user, Message message) {
        if (canReach(user) && attemptSucceeds()) {
            deliver(user, message);
            return new Response(ResponseCode.OK, "Sent via " + providerName, costPence);
        }
        return passToNext(user, message);
    }

    // does the user have the detail this provider needs?
    protected abstract boolean canReach(User user);

    // which of the user's details to send to
    protected abstract ContactDetail getRecipient(User user);

    // simulates an unreliable service: draws a random number from 0 to 1 and
    // succeeds only if it is at least the failure rate
    private boolean attemptSucceeds() {
        return RANDOM.nextDouble() >= failureRate;
    }

    private void deliver(User user, Message message) {
        System.out.println("sending " + message.getText() + " to " + getRecipient(user).getDisplayValue() + " through " + providerName);
    }

    private Response passToNext(User user, Message message) {
        if (next == null) {
            return new Response(ResponseCode.ALL_PROVIDERS_FAILED,
                    "no provider could deliver the message", 0);
        }
        return next.handle(user, message);
    }
}

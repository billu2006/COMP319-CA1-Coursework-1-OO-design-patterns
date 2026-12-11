package messaging;

//the BulkSend email service which sends to the user's email.
class BulkSendEmailProvider extends MessageHandler {
    //constants
    private static final String NAME = "BulkSend Email";
    private static final int COST_PENCE = 1;
    //no message is actually sent so failure is simulated with the constant FAILURE_RATE. this is the chance that one attempt fails, which makes the message fall through to the next provider.
    private static final double FAILURE_RATE = 0.2;

    BulkSendEmailProvider() {
        super(NAME, COST_PENCE, FAILURE_RATE);
    }

    @Override
    protected boolean canReach(User user) {
        return user.hasEmail();
    }

    @Override
    protected ContactDetail getRecipient(User user) {
        return user.getEmail();
    }
}

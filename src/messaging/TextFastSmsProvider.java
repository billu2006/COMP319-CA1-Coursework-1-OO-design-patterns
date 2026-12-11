package messaging;

// Concrete chain link: the TextFast SMS service, which sends to the user's phone.
class TextFastSmsProvider extends MessageHandler {

    private static final String NAME = "TextFast SMS";
    private static final int COST_PENCE = 8;
    //no message is actually sent so failure is simulated with the constant FAILURE_RATE. this is the chance that one attempt fails, which makes the message fall through to the next provider.
    private static final double FAILURE_RATE = 0.3;

    TextFastSmsProvider() {
        super(NAME, COST_PENCE, FAILURE_RATE);
    }

    @Override
    protected boolean canReach(User user) {
        return user.hasPhone();
    }

    @Override
    protected ContactDetail getRecipient(User user) {
        return user.getPhone();
    }
}

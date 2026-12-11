package messaging;

//CSoft SMS service which sends to the user's phone.
class CSoftSmsProvider extends MessageHandler {
    //constants
    private static final String NAME = "CSoft SMS";
    private static final int COST_IN_PENCE = 10;
    //no message is actually sent so failure is simulated with the constant FAILURE_RATE. this is the chance that one attempt fails, which makes the message fall through to the next provider.
    private static final double FAILURE_RATE = 0.2;

    CSoftSmsProvider() {
        super(NAME, COST_IN_PENCE, FAILURE_RATE);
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

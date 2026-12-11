package messaging;

//royal Post delivery, which sends to the user's postal address.
class RoyalPostProvider extends MessageHandler {

    private static final String NAME = "Royal Post";
    private static final int COST_PENCE = 85;
    //no message is actually sent so failure is simulated with the constant FAILURE_RATE. this is the chance that one attempt fails, which makes the message fall through to the next provider.
    private static final double FAILURE_RATE = 0.05;

    RoyalPostProvider() {
        super(NAME, COST_PENCE, FAILURE_RATE);
    }

    @Override
    protected boolean canReach(User user) {
        return user.hasAddress();
    }

    @Override
    protected ContactDetail getRecipient(User user) {
        return user.getAddress();
    }
}

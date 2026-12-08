package messaging;

// Concrete chain link: Royal Post delivery, which sends to the user's postal address.
class RoyalPostProvider extends MessageHandler {

    private static final String NAME = "Royal Post";
    private static final int COST_PENCE = 85;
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

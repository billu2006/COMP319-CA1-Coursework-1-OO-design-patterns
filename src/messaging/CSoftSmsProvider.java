package messaging;

// Concrete chain link: the CSoft SMS service, which sends to the user's phone.
class CSoftSmsProvider extends MessageHandler {

    private static final String NAME = "CSoft SMS";
    private static final int COST_PENCE = 10;
    private static final double FAILURE_RATE = 0.2;

    CSoftSmsProvider() {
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

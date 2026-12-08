package messaging;

// Concrete chain link: the TextFast SMS service, which sends to the user's phone.
class TextFastSmsProvider extends MessageHandler {

    private static final String NAME = "TextFast SMS";
    private static final int COST_PENCE = 8;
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

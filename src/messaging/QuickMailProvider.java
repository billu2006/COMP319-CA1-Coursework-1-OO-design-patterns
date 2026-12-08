package messaging;

// Concrete chain link: the QuickMail email service, which sends to the user's email.
class QuickMailProvider extends MessageHandler {

    private static final String NAME = "QuickMail";
    private static final int COST_PENCE = 1;
    private static final double FAILURE_RATE = 0.3;

    QuickMailProvider() {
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

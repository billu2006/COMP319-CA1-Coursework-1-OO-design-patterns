package messaging;

// Factory: builds and connects the right chain of providers for a message.
// The only class that knows which providers are used for which urgency, and in what order.
class ChainFactory {

    // returns the first link of the chain for this urgency
    MessageHandler createChain(Urgency urgency) {
        switch (urgency) {
            case URGENT:
                return buildUrgentChain();
            case NORMAL:
                return buildNormalChain();
            case LOW:
                return buildLowChain();
            default:
                throw new IllegalArgumentException("Unknown urgency: " + urgency);
        }
    }

    // fastest first: CSoft SMS -> TextFast SMS -> QuickMail
    private MessageHandler buildUrgentChain() {
        MessageHandler first = new CSoftSmsProvider();
        first.setNext(new TextFastSmsProvider()).setNext(new QuickMailProvider());
        return first;
    }

    // QuickMail -> BulkSend Email -> TextFast SMS
    private MessageHandler buildNormalChain() {
        MessageHandler first = new QuickMailProvider();
        first.setNext(new BulkSendEmailProvider()).setNext(new TextFastSmsProvider());
        return first;
    }

    // cheapest first: BulkSend Email -> Royal Post
    private MessageHandler buildLowChain() {
        MessageHandler first = new BulkSendEmailProvider();
        first.setNext(new RoyalPostProvider());
        return first;
    }
}

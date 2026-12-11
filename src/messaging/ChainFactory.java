package messaging;

//builds and connects the right chain of providers for a message.
//this is the only class that knows which providers are used for which urgency and in what order
class ChainFactory {

    //returns the first link of the chain for this urgency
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

    //we always want the fastest
    //the order goes: CSoft SMS -> TextFast SMS -> QuickMail
    private MessageHandler buildUrgentChain() {
        MessageHandler first = new CSoftSmsProvider();
        first.setNext(new TextFastSmsProvider()).setNext(new QuickMailProvider());
        return first;
    }

    //order goes: QuickMail -> BulkSend Email -> TextFast SMS
    private MessageHandler buildNormalChain() {
        MessageHandler first = new QuickMailProvider();
        first.setNext(new BulkSendEmailProvider()).setNext(new TextFastSmsProvider());
        return first;
    }

    //here we want the cheapest first: BulkSend Email -> Royal Post
    private MessageHandler buildLowChain() {
        MessageHandler first = new BulkSendEmailProvider();
        first.setNext(new RoyalPostProvider());
        return first;
    }
}

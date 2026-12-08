package messaging;

// Data class: the outcome of one send (result code, readable text, cost in pence).
public class Response {

    private final ResponseCode code;
    private final String text;
    private final int costPence;

    public Response(ResponseCode code, String text, int costPence) {
        this.code = code;
        this.text = text;
        this.costPence = costPence;
    }

    public ResponseCode getCode() {
        return code;
    }

    public String getText() {
        return text;
    }

    public int getCost() {
        return costPence;
    }

    public boolean isSuccess() {
        return code == ResponseCode.OK;
    }

    @Override
    public String toString() {
        return code + " | " + text + " | " + costPence + "p";
    }
}

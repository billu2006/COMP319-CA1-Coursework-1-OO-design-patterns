package messaging;

// The fixed set of possible outcomes of a send.
public enum ResponseCode {
    OK,
    ALL_PROVIDERS_FAILED,
    NO_VALID_CONTACT,
    INVALID_INPUT
}

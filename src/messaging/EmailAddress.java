package messaging;

// Value object: an email address that validates itself on construction.
public class EmailAddress implements ContactDetail {

    // ensures the format is user@domain.tld with no spaces and exactly one @
    private static final String EMAIL_FORMAT = "[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z]{2,}";

    private final String address;

    public EmailAddress(String address) {
        if (!isValidEmail(address)) {
            throw new IllegalArgumentException("invalid email address: " + address);
        }
        this.address = address;
    }

    private static boolean isValidEmail(String address) {
        return address != null && address.matches(EMAIL_FORMAT);
    }

    public String getAddress() {
        return address;
    }

    @Override
    public String getDisplayValue() {
        return address;
    }
}

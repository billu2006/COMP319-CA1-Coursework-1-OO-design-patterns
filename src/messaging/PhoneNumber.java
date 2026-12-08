package messaging;

// Value object: a phone number that validates itself on construction.
public class PhoneNumber implements ContactDetail {

    // UK national (0 then 10 digits) or international (+ then 7 to 15 digits)
    private static final String UK_FORMAT = "0\\d{10}";
    private static final String INTERNATIONAL_FORMAT = "\\+[1-9]\\d{6,14}";

    private final String number;

    public PhoneNumber(String number) {
        if (!isValidNumber(number)) {
            throw new IllegalArgumentException("Invalid phone number: " + number);
        }
        this.number = number.replace(" ", "");
    }

    private static boolean isValidNumber(String number) {
        if (number == null) {
            return false;
        }
        String digits = number.replace(" ", ""); // spaces are allowed for readability
        return digits.matches(UK_FORMAT) || digits.matches(INTERNATIONAL_FORMAT);
    }

    public String getNumber() {
        return number;
    }

    @Override
    public String getDisplayValue() {
        return number;
    }
}

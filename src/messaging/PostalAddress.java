package messaging;

// Value object: a postal address that validates itself on construction.
public class PostalAddress implements ContactDetail {

    // UK postcode: outward code (e.g. L69, SW1A), optional space, inward code (e.g. 3BX)
    private static final String POSTCODE_FORMAT = "[A-Z]{1,2}\\d[A-Z\\d]? ?\\d[A-Z]{2}";

    private final String street;
    private final String town;
    private final String postcode;

    public PostalAddress(String street, String town, String postcode) {
        if (street == null || street.isBlank()) {
            throw new IllegalArgumentException("Street is missing");
        }
        if (town == null || town.isBlank()) {
            throw new IllegalArgumentException("Town is missing");
        }
        if (!isValidPostcode(postcode)) {
            throw new IllegalArgumentException("Invalid postcode: " + postcode);
        }
        this.street = street;
        this.town = town;
        this.postcode = postcode.trim().toUpperCase();
    }

    private static boolean isValidPostcode(String postcode) {
        return postcode != null && postcode.trim().toUpperCase().matches(POSTCODE_FORMAT);
    }

    public String getStreet() {
        return street;
    }

    public String getTown() {
        return town;
    }

    public String getPostcode() {
        return postcode;
    }

    @Override
    public String getDisplayValue() {
        return street + ", " + town + ", " + postcode;
    }
}

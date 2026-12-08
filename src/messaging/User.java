package messaging;

// Data class: a name plus references to already-validated contact details.
// Any contact detail may be null, meaning the user did not supply it.
public class User {

    private final String name;
    private final PhoneNumber phone;
    private final EmailAddress email;
    private final PostalAddress address;

    public User(String name, PhoneNumber phone, EmailAddress email, PostalAddress address) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("User name is missing");
        }
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public PhoneNumber getPhone() {
        return phone;
    }

    public EmailAddress getEmail() {
        return email;
    }

    public PostalAddress getAddress() {
        return address;
    }

    public boolean hasPhone() {
        return phone != null;
    }

    public boolean hasEmail() {
        return email != null;
    }

    public boolean hasAddress() {
        return address != null;
    }

    public boolean hasAnyContact() {
        return hasPhone() || hasEmail() || hasAddress();
    }
}

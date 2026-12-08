package messaging;

// The shared type for all contact details, so providers can treat any of them the same way.
public interface ContactDetail {

    // the printable form of the contact, so providers can print any contact the same way
    String getDisplayValue();
}

/**
 * Enumeration representing different payment methods available in the ticket machine.
 *
 * @author Ticket Machine System
 * @version 2.0
 * @since 2025-12-10
 */
public enum PaymentMethod {
    /** Cash payment */
    CASH("Cash", "💵"),

    /** Credit card payment */
    CREDIT_CARD("Credit Card", "💳"),

    /** Debit card payment */
    DEBIT_CARD("Debit Card", "💳"),

    /** Mobile payment (e.g., Apple Pay, Google Pay) */
    MOBILE_PAY("Mobile Pay", "📱"),

    /** Contactless payment */
    CONTACTLESS("Contactless", "📡");

    /** Display name for the payment method */
    private final String displayName;

    /** Emoji icon for the payment method */
    private final String icon;

    /**
     * Constructs a PaymentMethod with display name and icon.
     *
     * @param displayName the human-readable name
     * @param icon the emoji icon
     */
    PaymentMethod(String displayName, String icon) {
        this.displayName = displayName;
        this.icon = icon;
    }

    /**
     * Gets the display name.
     *
     * @return the display name of the payment method
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * Gets the icon.
     *
     * @return the emoji icon of the payment method
     */
    public String getIcon() {
        return icon;
    }

    /**
     * Returns a string representation with icon and name.
     *
     * @return formatted string with icon and display name
     */
    @Override
    public String toString() {
        return icon + " " + displayName;
    }
}


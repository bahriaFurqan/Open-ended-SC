/**
 * Enumeration representing different types of transportation.
 *
 * @author Ticket Machine System
 * @version 2.0
 * @since 2025-12-10
 */
public enum TransportType {
    /** Train transportation */
    TRAIN("Train", "🚆"),

    /** Bus transportation */
    BUS("Bus", "🚌");

    /** Display name for the transport type */
    private final String displayName;

    /** Emoji icon for the transport type */
    private final String icon;

    /**
     * Constructs a TransportType with display name and icon.
     *
     * @param displayName the human-readable name
     * @param icon the emoji icon
     */
    TransportType(String displayName, String icon) {
        this.displayName = displayName;
        this.icon = icon;
    }

    /**
     * Gets the display name.
     *
     * @return the display name of the transport type
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * Gets the icon.
     *
     * @return the emoji icon of the transport type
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


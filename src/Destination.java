/**
 * Represents a destination with its name and base price.
 *
 * @author Ticket Machine System
 * @version 2.0
 * @since 2025-12-10
 */
public class Destination {

    /** Name of the destination */
    private final String name;

    /** Base price to travel to this destination */
    private final double basePrice;

    /** Type of transport for this destination */
    private final TransportType transportType;

    /**
     * Constructs a Destination with name, base price, and transport type.
     *
     * @param name the name of the destination
     * @param basePrice the base price to travel to this destination
     * @param transportType the type of transport (TRAIN or BUS)
     * @throws IllegalArgumentException if basePrice is negative
     */
    public Destination(String name, double basePrice, TransportType transportType) {
        if (basePrice < 0) {
            throw new IllegalArgumentException("Base price cannot be negative");
        }
        this.name = name;
        this.basePrice = basePrice;
        this.transportType = transportType;
    }

    /**
     * Gets the destination name.
     *
     * @return the name of the destination
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the base price for this destination.
     *
     * @return the base price
     */
    public double getBasePrice() {
        return basePrice;
    }

    /**
     * Gets the transport type for this destination.
     *
     * @return the transport type
     */
    public TransportType getTransportType() {
        return transportType;
    }

    /**
     * Returns a formatted string for display in UI components.
     * Format: "Destination Name - $XX.XX"
     *
     * @return formatted display string
     */
    public String getDisplayString() {
        return String.format("%s - $%.2f", name, basePrice);
    }

    /**
     * Returns a string representation of this destination.
     *
     * @return string with destination details
     */
    @Override
    public String toString() {
        return String.format("Destination[name=%s, price=$%.2f, transport=%s]",
                name, basePrice, transportType);
    }

    /**
     * Checks equality based on name and transport type.
     *
     * @param obj the object to compare with
     * @return true if destinations are equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Destination that = (Destination) obj;
        return name.equals(that.name) && transportType == that.transportType;
    }

    /**
     * Generates hash code based on name and transport type.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return name.hashCode() + transportType.hashCode();
    }
}


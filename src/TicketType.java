/**
 * Enumeration representing different types of tickets with their respective discounts.
 * Each ticket type has a specific discount percentage applied to the base price.
 *
 * @author Ticket Machine System
 * @version 2.0
 * @since 2025-12-10
 */
public enum TicketType {
    /** Adult ticket with full price (0% discount) */
    ADULT("Adult (Full Price)", 0.0, 1.0),

    /** Child ticket with 50% discount */
    CHILD("Child (50% Off)", 50.0, 0.5),

    /** Senior citizen ticket with 30% discount */
    SENIOR("Senior (30% Off)", 30.0, 0.7),

    /** Student ticket with 25% discount */
    STUDENT("Student (25% Off)", 25.0, 0.75);

    /** Display name for the ticket type */
    private final String displayName;

    /** Discount percentage (0-100) */
    private final double discountPercentage;

    /** Multiplier to apply to base price (1.0 = full price, 0.5 = 50% off) */
    private final double priceMultiplier;

    /**
     * Constructs a TicketType with display name, discount percentage, and price multiplier.
     *
     * @param displayName the human-readable name of the ticket type
     * @param discountPercentage the discount percentage (0-100)
     * @param priceMultiplier the multiplier to calculate final price
     */
    TicketType(String displayName, double discountPercentage, double priceMultiplier) {
        this.displayName = displayName;
        this.discountPercentage = discountPercentage;
        this.priceMultiplier = priceMultiplier;
    }

    /**
     * Gets the display name of the ticket type.
     *
     * @return the display name
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * Gets the discount percentage.
     *
     * @return the discount percentage (0-100)
     */
    public double getDiscountPercentage() {
        return discountPercentage;
    }

    /**
     * Gets the price multiplier.
     *
     * @return the price multiplier (e.g., 0.5 for 50% off)
     */
    public double getPriceMultiplier() {
        return priceMultiplier;
    }

    /**
     * Calculates the discounted price based on the base price.
     *
     * @param basePrice the original price before discount
     * @return the price after applying the discount
     */
    public double calculatePrice(double basePrice) {
        return basePrice * priceMultiplier;
    }

    /**
     * Returns the display name as string representation.
     *
     * @return the display name of the ticket type
     */
    @Override
    public String toString() {
        return displayName;
    }
}


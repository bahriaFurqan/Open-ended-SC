import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

/**
 * Represents a ticket for train or bus transportation.
 * This class encapsulates all information related to a single ticket purchase.
 *
 * @author Ticket Machine System
 * @version 2.0
 * @since 2025-12-10
 */
public class Ticket {

    /** Unique identifier for this ticket */
    private final String ticketId;

    /** Type of transport (TRAIN or BUS) */
    private final TransportType transportType;

    /** Destination name */
    private final String destination;

    /** Type of ticket (ADULT, CHILD, SENIOR, STUDENT) */
    private final TicketType ticketType;

    /** Number of tickets purchased */
    private final int quantity;

    /** Base price per ticket before discount */
    private final double basePrice;

    /** Total price after discount */
    private final double totalPrice;

    /** Date and time of purchase */
    private final LocalDateTime purchaseDateTime;

    /** Payment method used */
    private final PaymentMethod paymentMethod;

    /** Whether the ticket is valid */
    private boolean isValid;

    /**
     * Constructs a new Ticket with all necessary details.
     *
     * @param transportType the type of transport (TRAIN or BUS)
     * @param destination the destination name
     * @param ticketType the type of ticket (ADULT, CHILD, SENIOR, STUDENT)
     * @param quantity the number of tickets
     * @param basePrice the base price per ticket
     * @param totalPrice the total price after discounts
     * @param paymentMethod the payment method used
     */
    public Ticket(TransportType transportType, String destination, TicketType ticketType,
                  int quantity, double basePrice, double totalPrice, PaymentMethod paymentMethod) {
        this.ticketId = generateTicketId();
        this.transportType = transportType;
        this.destination = destination;
        this.ticketType = ticketType;
        this.quantity = quantity;
        this.basePrice = basePrice;
        this.totalPrice = totalPrice;
        this.purchaseDateTime = LocalDateTime.now();
        this.paymentMethod = paymentMethod;
        this.isValid = true;
    }

    /**
     * Generates a unique ticket ID using UUID.
     *
     * @return a unique ticket identifier string
     */
    private String generateTicketId() {
        return "TKT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    /**
     * Gets the ticket ID.
     *
     * @return the unique ticket identifier
     */
    public String getTicketId() {
        return ticketId;
    }

    /**
     * Gets the transport type.
     *
     * @return the transport type (TRAIN or BUS)
     */
    public TransportType getTransportType() {
        return transportType;
    }

    /**
     * Gets the destination.
     *
     * @return the destination name
     */
    public String getDestination() {
        return destination;
    }

    /**
     * Gets the ticket type.
     *
     * @return the ticket type (ADULT, CHILD, SENIOR, STUDENT)
     */
    public TicketType getTicketType() {
        return ticketType;
    }

    /**
     * Gets the quantity of tickets.
     *
     * @return the number of tickets
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Gets the base price per ticket.
     *
     * @return the base price
     */
    public double getBasePrice() {
        return basePrice;
    }

    /**
     * Gets the total price for all tickets.
     *
     * @return the total price after discounts
     */
    public double getTotalPrice() {
        return totalPrice;
    }

    /**
     * Gets the purchase date and time.
     *
     * @return the LocalDateTime when the ticket was purchased
     */
    public LocalDateTime getPurchaseDateTime() {
        return purchaseDateTime;
    }

    /**
     * Gets the payment method used.
     *
     * @return the payment method
     */
    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    /**
     * Checks if the ticket is valid.
     *
     * @return true if the ticket is valid, false otherwise
     */
    public boolean isValid() {
        return isValid;
    }

    /**
     * Invalidates this ticket (for cancellations or refunds).
     */
    public void invalidate() {
        this.isValid = false;
    }

    /**
     * Generates a formatted receipt string for this ticket.
     *
     * @return a formatted receipt string
     */
    public String generateReceipt() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        StringBuilder receipt = new StringBuilder();

        receipt.append("========================================\n");
        receipt.append("       TICKET MACHINE RECEIPT\n");
        receipt.append("========================================\n\n");
        receipt.append("Ticket ID:      ").append(ticketId).append("\n");
        receipt.append("Transport Type: ").append(transportType).append("\n");
        receipt.append("Destination:    ").append(destination).append("\n");
        receipt.append("Ticket Type:    ").append(ticketType.getDisplayName()).append("\n");
        receipt.append("Quantity:       ").append(quantity).append("\n");
        receipt.append("Base Price:     $").append(String.format("%.2f", basePrice)).append("\n");
        receipt.append("Discount:       ").append(ticketType.getDiscountPercentage()).append("%\n");
        receipt.append("\n----------------------------------------\n");
        receipt.append("TOTAL PAID:     $").append(String.format("%.2f", totalPrice)).append("\n");
        receipt.append("----------------------------------------\n\n");
        receipt.append("Payment Method: ").append(paymentMethod.getDisplayName()).append("\n");
        receipt.append("Purchase Time:  ").append(purchaseDateTime.format(formatter)).append("\n");
        receipt.append("Status:         ").append(isValid ? "✅ VALID" : "❌ INVALID").append("\n");
        receipt.append("\n========================================\n");
        receipt.append("  Thank you for using Ticket Machine!\n");
        receipt.append("  Please keep this receipt for your\n");
        receipt.append("  records and present when requested.\n");
        receipt.append("========================================");

        return receipt.toString();
    }

    /**
     * Returns a string representation of this ticket.
     *
     * @return a string containing the ticket's key information
     */
    @Override
    public String toString() {
        return String.format("Ticket[ID=%s, Type=%s, Destination=%s, Quantity=%d, Total=$%.2f]",
                ticketId, transportType, destination, quantity, totalPrice);
    }
}


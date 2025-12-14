import java.util.ArrayList;
import java.util.List;

/**
 * Manages the business logic for the ticket machine.
 * Handles destination management, price calculations, and ticket generation.
 *
 * @author Ticket Machine System
 * @version 2.0
 * @since 2025-12-10
 */
public class TicketManager {

    /** List of available train destinations */
    private final List<Destination> trainDestinations;

    /** List of available bus destinations */
    private final List<Destination> busDestinations;

    /** List of all purchased tickets */
    private final List<Ticket> purchasedTickets;

    /** Total revenue collected */
    private double totalRevenue;

    /**
     * Constructs a new TicketManager and initializes destinations.
     */
    public TicketManager() {
        trainDestinations = new ArrayList<>();
        busDestinations = new ArrayList<>();
        purchasedTickets = new ArrayList<>();
        totalRevenue = 0.0;
        initializeDestinations();
    }

    /**
     * Initializes the available destinations for both trains and buses.
     */
    private void initializeDestinations() {
        // Initialize train destinations
        trainDestinations.add(new Destination("New York", 45.00, TransportType.TRAIN));
        trainDestinations.add(new Destination("Boston", 38.00, TransportType.TRAIN));
        trainDestinations.add(new Destination("Philadelphia", 32.00, TransportType.TRAIN));
        trainDestinations.add(new Destination("Washington DC", 55.00, TransportType.TRAIN));
        trainDestinations.add(new Destination("Chicago", 89.00, TransportType.TRAIN));
        trainDestinations.add(new Destination("Los Angeles", 125.00, TransportType.TRAIN));

        // Initialize bus destinations
        busDestinations.add(new Destination("Downtown", 5.00, TransportType.BUS));
        busDestinations.add(new Destination("Airport", 15.00, TransportType.BUS));
        busDestinations.add(new Destination("Shopping Mall", 8.00, TransportType.BUS));
        busDestinations.add(new Destination("University", 6.50, TransportType.BUS));
        busDestinations.add(new Destination("Beach", 12.00, TransportType.BUS));
        busDestinations.add(new Destination("Suburb Center", 10.00, TransportType.BUS));
    }

    /**
     * Gets the list of destinations for the specified transport type.
     *
     * @param transportType the type of transport (TRAIN or BUS)
     * @return list of destinations for the specified transport type
     */
    public List<Destination> getDestinations(TransportType transportType) {
        return transportType == TransportType.TRAIN ? trainDestinations : busDestinations;
    }

    /**
     * Calculates the total price for a ticket purchase.
     *
     * @param basePrice the base price per ticket
     * @param ticketType the type of ticket (determines discount)
     * @param quantity the number of tickets
     * @return the total price after applying discounts
     */
    public double calculateTotalPrice(double basePrice, TicketType ticketType, int quantity) {
        return ticketType.calculatePrice(basePrice) * quantity;
    }

    /**
     * Processes a ticket purchase and generates a ticket.
     *
     * @param transportType the type of transport
     * @param destination the destination
     * @param ticketType the ticket type
     * @param quantity the number of tickets
     * @param paymentMethod the payment method used
     * @return the generated Ticket object
     * @throws IllegalArgumentException if quantity is less than 1
     */
    public Ticket purchaseTicket(TransportType transportType, Destination destination,
                                  TicketType ticketType, int quantity, PaymentMethod paymentMethod) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }

        double basePrice = destination.getBasePrice();
        double totalPrice = calculateTotalPrice(basePrice, ticketType, quantity);

        Ticket ticket = new Ticket(transportType, destination.getName(), ticketType,
                quantity, basePrice, totalPrice, paymentMethod);

        purchasedTickets.add(ticket);
        totalRevenue += totalPrice;

        return ticket;
    }

    /**
     * Gets the list of all purchased tickets.
     *
     * @return list of purchased tickets
     */
    public List<Ticket> getPurchasedTickets() {
        return new ArrayList<>(purchasedTickets);
    }

    /**
     * Gets the total revenue collected.
     *
     * @return the total revenue
     */
    public double getTotalRevenue() {
        return totalRevenue;
    }

    /**
     * Gets the count of valid tickets.
     *
     * @return the number of valid tickets
     */
    public int getValidTicketCount() {
        return (int) purchasedTickets.stream().filter(Ticket::isValid).count();
    }

    /**
     * Finds a ticket by its ID.
     *
     * @param ticketId the ticket ID to search for
     * @return the Ticket if found, null otherwise
     */
    public Ticket findTicketById(String ticketId) {
        return purchasedTickets.stream()
                .filter(t -> t.getTicketId().equals(ticketId))
                .findFirst()
                .orElse(null);
    }

    /**
     * Invalidates a ticket (for refunds or cancellations).
     *
     * @param ticketId the ID of the ticket to invalidate
     * @return true if ticket was found and invalidated, false otherwise
     */
    public boolean invalidateTicket(String ticketId) {
        Ticket ticket = findTicketById(ticketId);
        if (ticket != null && ticket.isValid()) {
            ticket.invalidate();
            totalRevenue -= ticket.getTotalPrice();
            return true;
        }
        return false;
    }

    /**
     * Generates a sales report with summary statistics.
     *
     * @return formatted sales report string
     */
    public String generateSalesReport() {
        StringBuilder report = new StringBuilder();
        report.append("========================================\n");
        report.append("         SALES REPORT\n");
        report.append("========================================\n\n");
        report.append("Total Tickets Sold:   ").append(purchasedTickets.size()).append("\n");
        report.append("Valid Tickets:        ").append(getValidTicketCount()).append("\n");
        report.append("Total Revenue:        $").append(String.format("%.2f", totalRevenue)).append("\n");
        report.append("\n========================================");
        return report.toString();
    }
}


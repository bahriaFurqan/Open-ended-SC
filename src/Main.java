import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class Main extends JFrame {

    private JRadioButton trainRadio;
    private JRadioButton busRadio;
    private JComboBox<String> destinationCombo;
    private JSpinner ticketSpinner;
    private JComboBox<TicketType> ticketTypeCombo;
    private JComboBox<PaymentMethod> paymentMethodCombo;
    private JLabel totalPriceLabel;
    private JTextArea receiptArea;
    private JButton calculateButton;
    private JButton purchaseButton;
    private JButton resetButton;
    private JButton historyButton;

    private final TicketManager ticketManager;
    private Destination selectedDestination;
    private double currentPrice;

    public Main() {
        ticketManager = new TicketManager();
        currentPrice = 0.0;

        setTitle("🎫 Ticket Machine - Modern Transport System");
        setSize(750, 950);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(0, 0));
        setLocationRelativeTo(null);
        setResizable(false);

        getContentPane().setBackground(new Color(245, 247, 250));

        JPanel wrapperPanel = new JPanel(new BorderLayout());
        wrapperPanel.setBackground(new Color(245, 247, 250));
        wrapperPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));

        wrapperPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        wrapperPanel.add(createMainPanel(), BorderLayout.CENTER);
        wrapperPanel.add(createBottomPanel(), BorderLayout.SOUTH);

        add(wrapperPanel, BorderLayout.CENTER);

        updateDestinations();
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                int w = getWidth();
                int h = getHeight();

                GradientPaint gp = new GradientPaint(
                    0, 0, new Color(74, 144, 226),
                    w, h, new Color(142, 84, 233)
                );
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        };

        headerPanel.setPreferredSize(new Dimension(750, 100));
        headerPanel.setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("🎫 Ticket Machine", JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 5, 0));

        JLabel subtitleLabel = new JLabel("Modern Transport Ticketing System", JLabel.CENTER);
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        subtitleLabel.setForeground(new Color(240, 245, 255));

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);
        titlePanel.add(titleLabel);
        titlePanel.add(subtitleLabel);

        headerPanel.add(titlePanel, BorderLayout.CENTER);

        return headerPanel;
    }

    private JPanel createMainPanel() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 35, 30, 35));
        mainPanel.setBackground(new Color(245, 247, 250));

        mainPanel.add(createTransportTypePanel());
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        mainPanel.add(createDestinationPanel());
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        mainPanel.add(createTicketTypePanel());
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        mainPanel.add(createTicketQuantityPanel());
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        mainPanel.add(createPaymentMethodPanel());
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        mainPanel.add(createTotalPricePanel());
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        mainPanel.add(createReceiptPanel());

        return mainPanel;
    }

    private JPanel createTransportTypePanel() {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2d.setColor(new Color(0, 0, 0, 10));
                g2d.fillRoundRect(2, 2, getWidth() - 4, getHeight() - 4, 15, 15);

                g2d.setColor(Color.WHITE);
                g2d.fillRoundRect(0, 0, getWidth() - 4, getHeight() - 4, 15, 15);
            }
        };

        panel.setLayout(new FlowLayout(FlowLayout.LEFT, 25, 18));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(3, 3, 3, 3),
            BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(5, 15, 5, 15),
                BorderFactory.createTitledBorder(
                    BorderFactory.createEmptyBorder(0, 0, 0, 0),
                    "🚂 Select Transport Type",
                    0,
                    0,
                    new Font("Segoe UI", Font.BOLD, 14),
                    new Color(60, 60, 60)
                )
            )
        ));

        trainRadio = new JRadioButton("🚆 Train", true);
        busRadio = new JRadioButton("🚌 Bus");

        ButtonGroup group = new ButtonGroup();
        group.add(trainRadio);
        group.add(busRadio);

        trainRadio.setFont(new Font("Segoe UI", Font.PLAIN, 17));
        busRadio.setFont(new Font("Segoe UI", Font.PLAIN, 17));
        trainRadio.setBackground(Color.WHITE);
        busRadio.setBackground(Color.WHITE);
        trainRadio.setFocusPainted(false);
        busRadio.setFocusPainted(false);
        trainRadio.setCursor(new Cursor(Cursor.HAND_CURSOR));
        busRadio.setCursor(new Cursor(Cursor.HAND_CURSOR));

        trainRadio.addActionListener(e -> updateDestinations());
        busRadio.addActionListener(e -> updateDestinations());

        panel.add(trainRadio);
        panel.add(Box.createRigidArea(new Dimension(60, 0)));
        panel.add(busRadio);

        return panel;
    }

    private JPanel createDestinationPanel() {
        JPanel panel = createModernCard();
        panel.setLayout(new FlowLayout(FlowLayout.LEFT, 25, 18));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(3, 3, 3, 3),
            BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(5, 15, 5, 15),
                BorderFactory.createTitledBorder(
                    BorderFactory.createEmptyBorder(0, 0, 0, 0),
                    "📍 Select Destination",
                    0,
                    0,
                    new Font("Segoe UI", Font.BOLD, 14),
                    new Color(60, 60, 60)
                )
            )
        ));

        JLabel label = new JLabel("Destination: ");
        label.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        label.setForeground(new Color(80, 80, 80));

        destinationCombo = new JComboBox<>();
        destinationCombo.setPreferredSize(new Dimension(380, 38));
        destinationCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        destinationCombo.setBackground(Color.WHITE);
        destinationCombo.setCursor(new Cursor(Cursor.HAND_CURSOR));

        panel.add(label);
        panel.add(destinationCombo);

        return panel;
    }

    private JPanel createTicketTypePanel() {
        JPanel panel = createModernCard();
        panel.setLayout(new FlowLayout(FlowLayout.LEFT, 25, 18));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(3, 3, 3, 3),
            BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(5, 15, 5, 15),
                BorderFactory.createTitledBorder(
                    BorderFactory.createEmptyBorder(0, 0, 0, 0),
                    "🎟️ Select Ticket Type",
                    0,
                    0,
                    new Font("Segoe UI", Font.BOLD, 14),
                    new Color(60, 60, 60)
                )
            )
        ));

        JLabel label = new JLabel("Ticket Type: ");
        label.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        label.setForeground(new Color(80, 80, 80));

        ticketTypeCombo = new JComboBox<>(TicketType.values());
        ticketTypeCombo.setPreferredSize(new Dimension(380, 38));
        ticketTypeCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        ticketTypeCombo.setBackground(Color.WHITE);
        ticketTypeCombo.setCursor(new Cursor(Cursor.HAND_CURSOR));

        panel.add(label);
        panel.add(ticketTypeCombo);

        return panel;
    }

    private JPanel createTicketQuantityPanel() {
        JPanel panel = createModernCard();
        panel.setLayout(new FlowLayout(FlowLayout.LEFT, 25, 18));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(3, 3, 3, 3),
            BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(5, 15, 5, 15),
                BorderFactory.createTitledBorder(
                    BorderFactory.createEmptyBorder(0, 0, 0, 0),
                    "🔢 Number of Tickets",
                    0,
                    0,
                    new Font("Segoe UI", Font.BOLD, 14),
                    new Color(60, 60, 60)
                )
            )
        ));

        JLabel label = new JLabel("Quantity: ");
        label.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        label.setForeground(new Color(80, 80, 80));

        SpinnerNumberModel model = new SpinnerNumberModel(1, 1, 10, 1);
        ticketSpinner = new JSpinner(model);
        ticketSpinner.setPreferredSize(new Dimension(120, 38));
        ticketSpinner.setFont(new Font("Segoe UI", Font.PLAIN, 15));

        JComponent editor = ticketSpinner.getEditor();
        if (editor instanceof JSpinner.DefaultEditor) {
            ((JSpinner.DefaultEditor) editor).getTextField().setHorizontalAlignment(JTextField.CENTER);
        }

        panel.add(label);
        panel.add(ticketSpinner);

        return panel;
    }

    private JPanel createPaymentMethodPanel() {
        JPanel panel = createModernCard();
        panel.setLayout(new FlowLayout(FlowLayout.LEFT, 25, 18));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(3, 3, 3, 3),
            BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(5, 15, 5, 15),
                BorderFactory.createTitledBorder(
                    BorderFactory.createEmptyBorder(0, 0, 0, 0),
                    "💳 Select Payment Method",
                    0,
                    0,
                    new Font("Segoe UI", Font.BOLD, 14),
                    new Color(60, 60, 60)
                )
            )
        ));

        JLabel label = new JLabel("Payment: ");
        label.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        label.setForeground(new Color(80, 80, 80));

        paymentMethodCombo = new JComboBox<>(PaymentMethod.values());
        paymentMethodCombo.setPreferredSize(new Dimension(380, 38));
        paymentMethodCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        paymentMethodCombo.setBackground(Color.WHITE);
        paymentMethodCombo.setCursor(new Cursor(Cursor.HAND_CURSOR));

        panel.add(label);
        panel.add(paymentMethodCombo);

        return panel;
    }

    private JPanel createTotalPricePanel() {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2d.setColor(new Color(0, 0, 0, 15));
                g2d.fillRoundRect(3, 3, getWidth() - 6, getHeight() - 6, 20, 20);

                GradientPaint gp = new GradientPaint(
                    0, 0, new Color(46, 213, 115),
                    getWidth(), getHeight(), new Color(0, 184, 148)
                );
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, 0, getWidth() - 6, getHeight() - 6, 20, 20);
            }
        };

        panel.setLayout(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JLabel titleLabel = new JLabel("💵 Total Price", JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        totalPriceLabel = new JLabel("$0.00", JLabel.CENTER);
        totalPriceLabel.setFont(new Font("Segoe UI", Font.BOLD, 42));
        totalPriceLabel.setForeground(Color.WHITE);

        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(totalPriceLabel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createReceiptPanel() {
        JPanel panel = createModernCard();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(3, 3, 3, 3),
            BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(5, 15, 10, 15),
                BorderFactory.createTitledBorder(
                    BorderFactory.createEmptyBorder(0, 0, 0, 0),
                    "📄 Receipt",
                    0,
                    0,
                    new Font("Segoe UI", Font.BOLD, 14),
                    new Color(60, 60, 60)
                )
            )
        ));

        receiptArea = new JTextArea(8, 40);
        receiptArea.setEditable(false);
        receiptArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        receiptArea.setBackground(new Color(252, 252, 254));
        receiptArea.setForeground(new Color(50, 50, 50));
        receiptArea.setMargin(new Insets(12, 12, 12, 12));
        receiptArea.setLineWrap(false);

        JScrollPane scrollPane = new JScrollPane(receiptArea);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(new Color(252, 252, 254));
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createBottomPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 10, 20, 10));
        panel.setBackground(new Color(245, 247, 250));

        calculateButton = createModernButton("💰 Calculate", new Color(52, 152, 219), new Color(41, 128, 185));
        purchaseButton = createModernButton("🎫 Purchase", new Color(46, 204, 113), new Color(39, 174, 96));
        resetButton = createModernButton("🔄 Reset", new Color(231, 76, 60), new Color(192, 57, 43));
        historyButton = createModernButton("📊 History", new Color(155, 89, 182), new Color(142, 68, 173));

        calculateButton.addActionListener(e -> calculatePrice());
        purchaseButton.addActionListener(e -> purchaseTicket());
        resetButton.addActionListener(e -> resetForm());
        historyButton.addActionListener(e -> showHistory());

        panel.add(calculateButton);
        panel.add(purchaseButton);
        panel.add(resetButton);
        panel.add(historyButton);

        return panel;
    }

    private JButton createModernButton(String text, Color normalColor, Color hoverColor) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                if (getModel().isPressed()) {
                    g2d.setColor(hoverColor.darker());
                } else if (getModel().isRollover()) {
                    g2d.setColor(hoverColor);
                } else {
                    g2d.setColor(normalColor);
                }

                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);

                g2d.setColor(getForeground());
                g2d.setFont(getFont());
                FontMetrics fm = g2d.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2d.drawString(getText(), x, y);
            }
        };

        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setPreferredSize(new Dimension(150, 48));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    private JPanel createModernCard() {
        return new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2d.setColor(new Color(0, 0, 0, 10));
                g2d.fillRoundRect(2, 2, getWidth() - 4, getHeight() - 4, 15, 15);

                g2d.setColor(Color.WHITE);
                g2d.fillRoundRect(0, 0, getWidth() - 4, getHeight() - 4, 15, 15);
            }
        };
    }

    private void updateDestinations() {
        destinationCombo.removeAllItems();

        TransportType transportType = trainRadio.isSelected() ? TransportType.TRAIN : TransportType.BUS;
        List<Destination> destinations = ticketManager.getDestinations(transportType);

        for (Destination dest : destinations) {
            destinationCombo.addItem(dest.getDisplayString());
        }

        currentPrice = 0.0;
        totalPriceLabel.setText("$0.00");
        receiptArea.setText("");
    }

    private void calculatePrice() {
        try {
            String destinationStr = (String) destinationCombo.getSelectedItem();
            if (destinationStr == null || destinationStr.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Please select a destination!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            TransportType transportType = trainRadio.isSelected() ? TransportType.TRAIN : TransportType.BUS;
            List<Destination> destinations = ticketManager.getDestinations(transportType);

            selectedDestination = null;
            for (Destination dest : destinations) {
                if (dest.getDisplayString().equals(destinationStr)) {
                    selectedDestination = dest;
                    break;
                }
            }

            if (selectedDestination == null) {
                JOptionPane.showMessageDialog(this,
                    "Invalid destination selected!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            TicketType ticketType = (TicketType) ticketTypeCombo.getSelectedItem();
            int quantity = (Integer) ticketSpinner.getValue();

            currentPrice = ticketManager.calculateTotalPrice(
                selectedDestination.getBasePrice(),
                ticketType,
                quantity
            );

            totalPriceLabel.setText(String.format("$%.2f", currentPrice));

            generatePreviewReceipt();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Error calculating price: " + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private void purchaseTicket() {
        if (currentPrice <= 0.0 || selectedDestination == null) {
            JOptionPane.showMessageDialog(this,
                "Please calculate the price first!",
                "Warning",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        int result = JOptionPane.showConfirmDialog(this,
            String.format("Confirm purchase of %s?\n\nPayment Method: %s",
                totalPriceLabel.getText(),
                paymentMethodCombo.getSelectedItem()),
            "Confirm Purchase",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);

        if (result == JOptionPane.YES_OPTION) {
            try {
                TransportType transportType = trainRadio.isSelected() ? TransportType.TRAIN : TransportType.BUS;
                TicketType ticketType = (TicketType) ticketTypeCombo.getSelectedItem();
                int quantity = (Integer) ticketSpinner.getValue();
                PaymentMethod paymentMethod = (PaymentMethod) paymentMethodCombo.getSelectedItem();

                Ticket ticket = ticketManager.purchaseTicket(
                    transportType,
                    selectedDestination,
                    ticketType,
                    quantity,
                    paymentMethod
                );

                receiptArea.setText(ticket.generateReceipt());

                JOptionPane.showMessageDialog(this,
                    String.format("✅ Ticket(s) purchased successfully!\n\n" +
                        "Ticket ID: %s\n" +
                        "Total Paid: %s\n" +
                        "Payment: %s",
                        ticket.getTicketId(),
                        totalPriceLabel.getText(),
                        paymentMethod.getDisplayName()),
                    "Purchase Successful",
                    JOptionPane.INFORMATION_MESSAGE);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                    "Error processing purchase: " + ex.getMessage(),
                    "Purchase Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void generatePreviewReceipt() {
        if (selectedDestination == null) return;

        StringBuilder receipt = new StringBuilder();
        receipt.append("========================================\n");
        receipt.append("       TICKET MACHINE RECEIPT\n");
        receipt.append("           (PREVIEW)\n");
        receipt.append("========================================\n\n");

        TransportType transportType = trainRadio.isSelected() ? TransportType.TRAIN : TransportType.BUS;
        TicketType ticketType = (TicketType) ticketTypeCombo.getSelectedItem();
        int quantity = (Integer) ticketSpinner.getValue();

        receipt.append("Transport Type: ").append(transportType.getDisplayName()).append("\n");
        receipt.append("Destination:    ").append(selectedDestination.getName()).append("\n");
        receipt.append("Ticket Type:    ").append(ticketType.getDisplayName()).append("\n");
        receipt.append("Quantity:       ").append(quantity).append("\n");
        receipt.append("Base Price:     $").append(String.format("%.2f", selectedDestination.getBasePrice())).append("\n");
        receipt.append("Discount:       ").append((int)ticketType.getDiscountPercentage()).append("%\n");
        receipt.append("\n----------------------------------------\n");
        receipt.append("TOTAL:          $").append(String.format("%.2f", currentPrice)).append("\n");
        receipt.append("----------------------------------------\n\n");
        receipt.append("Payment Method: ").append(paymentMethodCombo.getSelectedItem()).append("\n");
        receipt.append("Status:         Pending Payment\n");
        receipt.append("\n========================================\n");
        receipt.append("  Click 'Purchase Ticket' to complete\n");
        receipt.append("========================================");

        receiptArea.setText(receipt.toString());
    }

    private void resetForm() {
        trainRadio.setSelected(true);
        updateDestinations();
        destinationCombo.setSelectedIndex(0);
        ticketTypeCombo.setSelectedIndex(0);
        ticketSpinner.setValue(1);
        paymentMethodCombo.setSelectedIndex(0);
        totalPriceLabel.setText("$0.00");
        receiptArea.setText("");
        currentPrice = 0.0;
        selectedDestination = null;
    }

    private void showHistory() {
        List<Ticket> tickets = ticketManager.getPurchasedTickets();

        if (tickets.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "No transactions yet!",
                "Transaction History",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        JDialog historyDialog = new JDialog(this, "Transaction History", true);
        historyDialog.setSize(600, 500);
        historyDialog.setLocationRelativeTo(this);
        historyDialog.setLayout(new BorderLayout(10, 10));

        JTextArea historyArea = new JTextArea();
        historyArea.setEditable(false);
        historyArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        historyArea.setMargin(new Insets(10, 10, 10, 10));

        StringBuilder history = new StringBuilder();
        history.append("========================================\n");
        history.append("      TRANSACTION HISTORY\n");
        history.append("========================================\n\n");

        for (int i = 0; i < tickets.size(); i++) {
            Ticket ticket = tickets.get(i);
            history.append(String.format("Transaction #%d\n", i + 1));
            history.append("---------------------------\n");
            history.append(String.format("Ticket ID:    %s\n", ticket.getTicketId()));
            history.append(String.format("Type:         %s %s\n",
                ticket.getTransportType().getIcon(),
                ticket.getTransportType().getDisplayName()));
            history.append(String.format("Destination:  %s\n", ticket.getDestination()));
            history.append(String.format("Ticket Type:  %s\n", ticket.getTicketType().getDisplayName()));
            history.append(String.format("Quantity:     %d\n", ticket.getQuantity()));
            history.append(String.format("Total:        $%.2f\n", ticket.getTotalPrice()));
            history.append(String.format("Payment:      %s\n", ticket.getPaymentMethod().getDisplayName()));
            history.append(String.format("Status:       %s\n", ticket.isValid() ? "✅ Valid" : "❌ Invalid"));
            history.append("\n");
        }

        history.append("========================================\n");
        history.append(ticketManager.generateSalesReport());

        historyArea.setText(history.toString());

        JScrollPane scrollPane = new JScrollPane(historyArea);
        historyDialog.add(scrollPane, BorderLayout.CENTER);

        JButton closeButton = new JButton("Close");
        closeButton.setPreferredSize(new Dimension(100, 35));
        closeButton.addActionListener(e -> historyDialog.dispose());

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(closeButton);
        historyDialog.add(buttonPanel, BorderLayout.SOUTH);

        historyDialog.setVisible(true);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("Could not set look and feel: " + e.getMessage());
        }

        SwingUtilities.invokeLater(() -> {
            Main ticketMachine = new Main();
            ticketMachine.setVisible(true);
        });
    }
}

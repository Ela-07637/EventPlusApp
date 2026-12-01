import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.geom.Arc2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class EventPlusApp extends JFrame {

    // Layout Navigation
    private CardLayout mainCardLayout;
    private JPanel mainCardPanel;
    private CardLayout contentCardLayout;
    private JPanel contentCardPanel;

    // Welcome Screen Components
    private JTextField welcomeNameField;
    private JLabel welcomeGreetingLabel;

    // Booking Form Components
    private JTextField customerField, adminField, eventTitleField, budgetField, dateField, timeField;
    private JComboBox<String> eventTypeBox, durationBox;
    private JSlider guestSlider;
    private JLabel guestLabel, venueAssignedLabel;

    // Live Studio Preview Components
    private JLabel liveSummaryHtmlLabel;
    private JLabel liveInviteHtmlLabel;
    private boolean inviteBurgundyTheme = false;

    // Data & Analytics State
    private final List<EventBooking> bookings = new ArrayList<>();
    private DefaultTableModel tableModel;
    private JTable ledgerTable;

    // Analytics Components
    private JLabel statEventsVal, statEventsSub;
    private JLabel statRevenueVal, statRevenueSub;
    private JLabel statProfitVal, statProfitSub;
    private JLabel statGuestsVal, statGuestsSub;
    private JLabel analyticsInsightsLabel;
    private DefaultTableModel categoryTableModel;
    private CategoryBarChartPanel barChartPanel;
    private VenueDonutChartPanel donutChartPanel;

    public EventPlusApp() {
        setTitle("EventPlus — White Atelier & Data Analytics Suite");
        setSize(1220, 810);
        setMinimumSize(new Dimension(1060, 720));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        mainCardLayout = new CardLayout();
        mainCardPanel = new JPanel(mainCardLayout);
        mainCardPanel.setBackground(ThemeStyle.PURE_WHITE);

        mainCardPanel.add(createHeroPanel(), "HERO");
        mainCardPanel.add(createWelcomePanel(), "WELCOME");
        mainCardPanel.add(createMainWorkspace(), "WORKSPACE");

        add(mainCardPanel);
        updateLivePreviews();
        refreshAnalyticsMetrics();
        mainCardLayout.show(mainCardPanel, "HERO");
    }

    // ==================== 1. OPENING VIEW (WHITE & BURGUNDY ATELIER) ====================
    private JPanel createHeroPanel() {
        JPanel outer = new JPanel(new BorderLayout());
        outer.setBackground(ThemeStyle.PURE_WHITE);
        outer.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(22, 22, 22, 22),
                BorderFactory.createLineBorder(ThemeStyle.BURGUNDY_PRIMARY, 2)
        ));

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(ThemeStyle.PURE_WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(8, 20, 8, 20);

        String heroHtml = "<html><body style='text-align:center; width:640px; font-family:SansSerif;'>"
                + "<div style='color:#801830; font-size:11px; margin-bottom:14px;'>"
                + "  ✦ &nbsp; BESPOKE EVENT ATELIER &amp; DATA ANALYTICS SUITE &nbsp; ✦"
                + "</div>"
                + "<div style='display:inline-block; background-color:#801830; color:#F7D794; font-family:Serif; font-size:24px; padding:8px 18px; margin-bottom:14px;'>"
                + "  <b>E+</b>"
                + "</div>"
                + "<div style='font-family:Serif; font-size:48px; color:#2A0810; margin-bottom:6px;'>"
                + "  <b>Event<span style='color:#801830;'>Plus</span></b>"
                + "</div>"
                + "<div style='font-family:Serif; font-style:italic; font-size:21px; color:#801830; margin-bottom:14px;'>"
                + "  Where Every Event Meets Your Imagination."
                + "</div>"
                + "<div style='font-size:12px; color:#6E4752; line-height:1.5; margin-bottom:24px;'>"
                + "  Curate elevated celebrations, preview stationery &amp; margins in real time,<br>"
                + "  and track revenue, venue utilization &amp; category profitability with live visual analytics."
                + "</div>"
                + "<table width='100%' cellspacing='12' cellpadding='12'>"
                + "  <tr>"
                + "    <td style='background-color:#FDF8F9; border:1px solid #D9B8C0; text-align:center;'>"
                + "      <div style='color:#801830; font-size:12px;'><b>✦ Curated Tiers</b></div>"
                + "      <div style='color:#6E4752; font-size:10px; margin-top:3px;'>Auto-matched to budget</div>"
                + "    </td>"
                + "    <td style='background-color:#FDF8F9; border:1px solid #D9B8C0; text-align:center;'>"
                + "      <div style='color:#801830; font-size:12px;'><b>◈ Live Studio</b></div>"
                + "      <div style='color:#6E4752; font-size:10px; margin-top:3px;'>Instant folio &amp; invitation</div>"
                + "    </td>"
                + "    <td style='background-color:#FDF8F9; border:1px solid #D9B8C0; text-align:center;'>"
                + "      <div style='color:#801830; font-size:12px;'><b>▤ Data Analytics</b></div>"
                + "      <div style='color:#6E4752; font-size:10px; margin-top:3px;'>Interactive charts &amp; P&amp;L</div>"
                + "    </td>"
                + "  </tr>"
                + "</table>"
                + "</body></html>";

        JLabel heroBanner = new JLabel(heroHtml);

        JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 0));
        buttonRow.setOpaque(false);

        JButton enterBtn = new JButton("<html><b>✦ Enter EventPlus Atelier</b></html>");
        ThemeStyle.stylePrimaryButton(enterBtn);
        enterBtn.addActionListener(e -> {
            mainCardLayout.show(mainCardPanel, "WELCOME");
            welcomeNameField.requestFocusInWindow();
        });

        JButton analyticsQuickBtn = new JButton("<html><b>◈ Open Data Analytics</b></html>");
        ThemeStyle.styleSecondaryButton(analyticsQuickBtn);
        analyticsQuickBtn.addActionListener(e -> {
            contentCardLayout.show(contentCardPanel, "ANALYTICS");
            mainCardLayout.show(mainCardPanel, "WORKSPACE");
        });

        buttonRow.add(enterBtn);
        buttonRow.add(analyticsQuickBtn);

        centerPanel.add(heroBanner, gbc);
        centerPanel.add(Box.createVerticalStrut(14), gbc);
        centerPanel.add(buttonRow, gbc);

        outer.add(centerPanel, BorderLayout.CENTER);
        return outer;
    }

    // ==================== 2. CONCIERGE WELCOME SCREEN ====================
    private JPanel createWelcomePanel() {
        JPanel outer = new JPanel(new GridBagLayout());
        outer.setBackground(ThemeStyle.SOFT_BLUSH);

        JPanel card = new JPanel(new BorderLayout(0, 18));
        card.setBackground(ThemeStyle.PURE_WHITE);
        card.setPreferredSize(new Dimension(660, 490));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeStyle.BURGUNDY_PRIMARY, 2),
                new EmptyBorder(32, 38, 32, 38)
        ));

        welcomeGreetingLabel = new JLabel();
        updateWelcomeGreeting("");

        JPanel inputBlock = new JPanel(new BorderLayout(0, 6));
        inputBlock.setBackground(ThemeStyle.PURE_WHITE);
        JLabel promptLbl = new JLabel("<html><span style='color:#801830; font-size:11px;'><b>YOUR NAME OR HOST ORGANIZATION (OPTIONAL)</b></span></html>");
        welcomeNameField = new JTextField();
        ThemeStyle.styleInput(welcomeNameField);
        welcomeNameField.setFont(new Font("SansSerif", Font.PLAIN, 14));

        welcomeNameField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { syncWelcomeName(); }
            public void removeUpdate(DocumentEvent e) { syncWelcomeName(); }
            public void changedUpdate(DocumentEvent e) { syncWelcomeName(); }
        });

        inputBlock.add(promptLbl, BorderLayout.NORTH);
        inputBlock.add(welcomeNameField, BorderLayout.CENTER);

        String stepsHtml = "<html><body style='width:570px; font-family:SansSerif;'>"
                + "<table width='100%' cellspacing='8' cellpadding='10' style='background-color:#FDF8F9; border:1px solid #E8CFD5;'>"
                + "  <tr>"
                + "    <td width='33%' valign='top'>"
                + "      <div style='color:#801830; font-size:10px;'><b>STEP 01</b></div>"
                + "      <div style='color:#2A0810; font-size:12px; margin-top:2px;'><b>Curate Details</b></div>"
                + "      <div style='color:#6E4752; font-size:10px; margin-top:2px;'>Set guest scale, date, and target budget.</div>"
                + "    </td>"
                + "    <td width='33%' valign='top' style='border-left:1px solid #E8CFD5;'>"
                + "      <div style='color:#801830; font-size:10px;'><b>STEP 02</b></div>"
                + "      <div style='color:#2A0810; font-size:12px; margin-top:2px;'><b>Preview Studio</b></div>"
                + "      <div style='color:#6E4752; font-size:10px; margin-top:2px;'>Inspect live margins &amp; digital stationery.</div>"
                + "    </td>"
                + "    <td width='33%' valign='top' style='border-left:1px solid #E8CFD5;'>"
                + "      <div style='color:#801830; font-size:10px;'><b>STEP 03</b></div>"
                + "      <div style='color:#2A0810; font-size:12px; margin-top:2px;'><b>Track Analytics</b></div>"
                + "      <div style='color:#6E4752; font-size:10px; margin-top:2px;'>Monitor revenue, venues &amp; category P&amp;L.</div>"
                + "    </td>"
                + "  </tr>"
                + "</table>"
                + "</body></html>";

        JPanel centerStack = new JPanel(new BorderLayout(0, 16));
        centerStack.setBackground(ThemeStyle.PURE_WHITE);
        centerStack.add(inputBlock, BorderLayout.NORTH);
        centerStack.add(new JLabel(stepsHtml), BorderLayout.CENTER);

        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(ThemeStyle.PURE_WHITE);

        JButton backBtn = new JButton("<html><b>← Opening</b></html>");
        ThemeStyle.styleSecondaryButton(backBtn);
        backBtn.addActionListener(e -> mainCardLayout.show(mainCardPanel, "HERO"));

        JButton proceedBtn = new JButton("<html><b>✦ Continue to Event Booking →</b></html>");
        ThemeStyle.stylePrimaryButton(proceedBtn);
        proceedBtn.addActionListener(e -> {
            contentCardLayout.show(contentCardPanel, "PLANNER");
            mainCardLayout.show(mainCardPanel, "WORKSPACE");
        });

        footer.add(backBtn, BorderLayout.WEST);
        footer.add(proceedBtn, BorderLayout.EAST);

        card.add(welcomeGreetingLabel, BorderLayout.NORTH);
        card.add(centerStack, BorderLayout.CENTER);
        card.add(footer, BorderLayout.SOUTH);

        outer.add(card);
        return outer;
    }

    private void syncWelcomeName() {
        String name = welcomeNameField.getText().trim();
        updateWelcomeGreeting(name);
        if (customerField != null) {
            customerField.setText(name);
        }
    }

    private void updateWelcomeGreeting(String name) {
        String display = name.isEmpty() ? "Honored Guest" : EventBooking.escapeHtml(name);
        welcomeGreetingLabel.setText("<html><body style='width:570px; font-family:SansSerif;'>"
                + "<div style='color:#801830; font-size:10px;'><b>✦ CONCIERGE WELCOME SUITE</b></div>"
                + "<div style='font-family:Serif; font-size:28px; color:#2A0810; margin-top:4px;'>"
                + "  Welcome, <span style='color:#801830;'>" + display + "</span>"
                + "</div>"
                + "<div style='font-size:12px; color:#6E4752; margin-top:6px; line-height:1.4;'>"
                + "  Your private reservation desk is ready. Personalize your host profile below before entering the booking studio."
                + "</div>"
                + "</body></html>");
    }

    // ==================== 3. MAIN WORKSPACE ====================
    private JPanel createMainWorkspace() {
        JPanel workspace = new JPanel(new BorderLayout());
        workspace.setBackground(ThemeStyle.PURE_WHITE);

        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(ThemeStyle.SOFT_BLUSH);
        sidebar.setPreferredSize(new Dimension(245, 0));
        sidebar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 0, 2, ThemeStyle.BURGUNDY_PRIMARY),
                new EmptyBorder(24, 16, 24, 16)
        ));

        JLabel brandLabel = new JLabel("<html><div style='text-align:center;'>"
                + "<span style='background-color:#801830; color:#F7D794; font-family:Serif; font-size:15px; padding:3px 9px;'><b>E+</b></span><br><br>"
                + "<span style='font-family:Serif; font-size:23px; color:#2A0810;'><b>Event<span style='color:#801830;'>Plus</span></b></span><br>"
                + "<span style='font-family:SansSerif; font-size:9px; color:#801830;'>WHITE ATELIER SUITE</span>"
                + "</div></html>");
        brandLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebar.add(brandLabel);
        sidebar.add(Box.createVerticalStrut(30));

        sidebar.add(createNavButton("<html><b>✦ &nbsp;Plan &amp; Book Event</b></html>", "PLANNER"));
        sidebar.add(Box.createVerticalStrut(10));
        sidebar.add(createNavButton("<html><b>▤ &nbsp;Scheduled Events</b></html>", "SCHEDULED"));
        sidebar.add(Box.createVerticalStrut(10));
        sidebar.add(createNavButton("<html><b>◈ &nbsp;Data Analytics</b></html>", "ANALYTICS"));

        sidebar.add(Box.createVerticalGlue());

        JButton backWelcomeBtn = new JButton("<html><b>← Welcome Suite</b></html>");
        backWelcomeBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        backWelcomeBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        ThemeStyle.styleSecondaryButton(backWelcomeBtn);
        backWelcomeBtn.addActionListener(e -> mainCardLayout.show(mainCardPanel, "WELCOME"));
        sidebar.add(backWelcomeBtn);

        contentCardLayout = new CardLayout();
        contentCardPanel = new JPanel(contentCardLayout);
        contentCardPanel.setBackground(ThemeStyle.PURE_WHITE);

        contentCardPanel.add(createPlannerSection(), "PLANNER");
        contentCardPanel.add(createScheduledSection(), "SCHEDULED");
        contentCardPanel.add(createAnalyticsSection(), "ANALYTICS");

        workspace.add(sidebar, BorderLayout.WEST);
        workspace.add(contentCardPanel, BorderLayout.CENTER);

        return workspace;
    }

    private JButton createNavButton(String htmlText, String cardName) {
        JButton btn = new JButton(htmlText);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        ThemeStyle.stylePrimaryButton(btn);
        btn.addActionListener(e -> contentCardLayout.show(contentCardPanel, cardName));
        return btn;
    }

    // ==================== SECTION A: PLAN & BOOK EVENT ====================
    private JPanel createPlannerSection() {
        JPanel panel = new JPanel(new BorderLayout(18, 14));
        panel.setBackground(ThemeStyle.PURE_WHITE);
        panel.setBorder(new EmptyBorder(20, 24, 20, 24));

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(ThemeStyle.PURE_WHITE);
        topBar.add(ThemeStyle.createSectionHeader(
                "Interactive Reservation Studio",
                "Plan & Book Your Event",
                "Configure client details, budget, and guest count to preview live margins and digital stationery."
        ), BorderLayout.WEST);

        JButton sampleBtn = new JButton("<html><b>✦ Load Sample Gala</b></html>");
        ThemeStyle.styleSecondaryButton(sampleBtn);
        sampleBtn.addActionListener(e -> loadSampleEvent());
        JPanel btnHolder = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 8));
        btnHolder.setBackground(ThemeStyle.PURE_WHITE);
        btnHolder.add(sampleBtn);
        topBar.add(btnHolder, BorderLayout.EAST);

        panel.add(topBar, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(0, 2, 12, 10));
        formPanel.setBackground(ThemeStyle.PURE_WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeStyle.BURGUNDY_PRIMARY, 1),
                new EmptyBorder(16, 18, 16, 18)
        ));

        customerField = new JTextField();
        adminField = new JTextField("Admin Elena Vance");
        eventTitleField = new JTextField();
        eventTypeBox = new JComboBox<>(EventBooking.EVENT_CATEGORIES);
        budgetField = new JTextField("250000");
        dateField = new JTextField("2026-12-18");
        timeField = new JTextField("18:00");
        durationBox = new JComboBox<>(new String[]{"2 Hours", "4 Hours", "6 Hours", "8 Hours"});
        durationBox.setSelectedIndex(1);

        guestSlider = new JSlider(10, 1000, 180);
        guestSlider.setBackground(ThemeStyle.PURE_WHITE);
        guestSlider.setForeground(ThemeStyle.BURGUNDY_PRIMARY);
        guestSlider.setMajorTickSpacing(250);
        guestSlider.setPaintTicks(true);

        guestLabel = new JLabel("<html><b style='color:#801830;'>180 Guests</b></html>");
        venueAssignedLabel = new JLabel("<html><span style='color:#6E4752; font-size:10px;'>Assigned Hall: <b style='color:#801830;'>"
                + EventBooking.getAssignedVenue(180) + "</b></span></html>");

        ThemeStyle.styleInput(customerField);
        ThemeStyle.styleInput(adminField);
        ThemeStyle.styleInput(eventTitleField);
        ThemeStyle.styleInput(eventTypeBox);
        ThemeStyle.styleInput(budgetField);
        ThemeStyle.styleInput(dateField);
        ThemeStyle.styleInput(timeField);
        ThemeStyle.styleInput(durationBox);

        ThemeStyle.addFormField(formPanel, "Customer Full Name:", customerField);
        ThemeStyle.addFormField(formPanel, "Assigned Coordinator:", adminField);
        ThemeStyle.addFormField(formPanel, "Event Title:", eventTitleField);
        ThemeStyle.addFormField(formPanel, "Event Type:", eventTypeBox);
        ThemeStyle.addFormField(formPanel, "Target Budget (₱):", budgetField);
        ThemeStyle.addFormField(formPanel, "Event Date (YYYY-MM-DD):", dateField);
        ThemeStyle.addFormField(formPanel, "Start Time:", timeField);
        ThemeStyle.addFormField(formPanel, "Duration:", durationBox);

        JLabel guestTitle = new JLabel("<html><span style='color:#2A0810; font-size:11px;'><b>Expected Attendees:</b></span></html>");
        formPanel.add(guestTitle);

        JPanel guestPanel = new JPanel(new BorderLayout(5, 2));
        guestPanel.setBackground(ThemeStyle.PURE_WHITE);
        guestPanel.add(guestSlider, BorderLayout.CENTER);
        guestPanel.add(guestLabel, BorderLayout.EAST);
        guestPanel.add(venueAssignedLabel, BorderLayout.SOUTH);
        formPanel.add(guestPanel);

        JPanel studioPanel = createLiveStudioPanel();

        DocumentListener updateListener = new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { updateLivePreviews(); }
            public void removeUpdate(DocumentEvent e) { updateLivePreviews(); }
            public void changedUpdate(DocumentEvent e) { updateLivePreviews(); }
        };
        customerField.getDocument().addDocumentListener(updateListener);
        adminField.getDocument().addDocumentListener(updateListener);
        eventTitleField.getDocument().addDocumentListener(updateListener);
        budgetField.getDocument().addDocumentListener(updateListener);
        dateField.getDocument().addDocumentListener(updateListener);
        timeField.getDocument().addDocumentListener(updateListener);

        eventTypeBox.addActionListener(e -> updateLivePreviews());
        durationBox.addActionListener(e -> updateLivePreviews());

        guestSlider.addChangeListener(e -> {
            int val = guestSlider.getValue();
            guestLabel.setText("<html><b style='color:#801830;'>" + val + " Guests</b></html>");
            venueAssignedLabel.setText("<html><span style='color:#6E4752; font-size:10px;'>Assigned Hall: <b style='color:#801830;'>"
                    + EventBooking.getAssignedVenue(val) + "</b></span></html>");
            updateLivePreviews();
        });

        JPanel splitPane = new JPanel(new BorderLayout(18, 0));
        splitPane.setOpaque(false);
        splitPane.add(formPanel, BorderLayout.CENTER);
        splitPane.add(studioPanel, BorderLayout.EAST);
        panel.add(splitPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createLiveStudioPanel() {
        JPanel studioPanel = new JPanel(new BorderLayout());
        studioPanel.setPreferredSize(new Dimension(395, 0));
        studioPanel.setBackground(ThemeStyle.PURE_WHITE);
        studioPanel.setBorder(BorderFactory.createLineBorder(ThemeStyle.BURGUNDY_PRIMARY, 2));

        JTabbedPane studioTabs = new JTabbedPane();
        studioTabs.setBackground(ThemeStyle.SOFT_BLUSH);
        studioTabs.setForeground(ThemeStyle.BURGUNDY_PRIMARY);
        studioTabs.setFont(new Font("SansSerif", Font.BOLD, 11));

        liveSummaryHtmlLabel = new JLabel();
        liveSummaryHtmlLabel.setVerticalAlignment(SwingConstants.TOP);
        JScrollPane folioScroll = new JScrollPane(liveSummaryHtmlLabel);
        folioScroll.setBorder(null);
        folioScroll.getViewport().setBackground(ThemeStyle.PURE_WHITE);
        studioTabs.addTab("▤ Live Folio", folioScroll);

        JPanel inviteWrapper = new JPanel(new BorderLayout());
        inviteWrapper.setBackground(ThemeStyle.SOFT_BLUSH);

        liveInviteHtmlLabel = new JLabel();
        liveInviteHtmlLabel.setHorizontalAlignment(SwingConstants.CENTER);
        liveInviteHtmlLabel.setVerticalAlignment(SwingConstants.CENTER);
        JScrollPane inviteScroll = new JScrollPane(liveInviteHtmlLabel);
        inviteScroll.setBorder(null);
        inviteScroll.getViewport().setBackground(ThemeStyle.SOFT_BLUSH);

        JButton toggleInviteThemeBtn = new JButton("<html><b>◐ Toggle Ivory / Burgundy Card</b></html>");
        ThemeStyle.styleSecondaryButton(toggleInviteThemeBtn);
        toggleInviteThemeBtn.addActionListener(e -> {
            inviteBurgundyTheme = !inviteBurgundyTheme;
            updateLivePreviews();
        });

        inviteWrapper.add(inviteScroll, BorderLayout.CENTER);
        inviteWrapper.add(toggleInviteThemeBtn, BorderLayout.SOUTH);
        studioTabs.addTab("◈ E-Invitation Preview", inviteWrapper);

        JButton confirmBtn = new JButton("<html><b>✦ Confirm &amp; Issue Event Pass</b></html>");
        ThemeStyle.stylePrimaryButton(confirmBtn);
        confirmBtn.addActionListener(e -> submitBooking());

        studioPanel.add(studioTabs, BorderLayout.CENTER);
        studioPanel.add(confirmBtn, BorderLayout.SOUTH);

        return studioPanel;
    }

    private void loadSampleEvent() {
        if (customerField.getText().trim().isEmpty()) {
            customerField.setText("Camille & Rafael Mendoza");
        }
        eventTitleField.setText("The Winter Rose Symphony Gala");
        eventTypeBox.setSelectedItem("Gala Dinner");
        budgetField.setText("350000");
        dateField.setText("2026-12-20");
        timeField.setText("19:00");
        durationBox.setSelectedItem("6 Hours");
        guestSlider.setValue(240);
        updateLivePreviews();
    }

    private void updateLivePreviews() {
        String title = eventTitleField.getText().trim();
        String type = eventTypeBox.getSelectedItem().toString();
        String customer = customerField.getText().trim();
        String admin = adminField.getText().trim();
        String date = dateField.getText().trim();
        String time = timeField.getText().trim();
        String duration = durationBox.getSelectedItem().toString();
        int guests = guestSlider.getValue();
        int budget = parseBudget();

        liveSummaryHtmlLabel.setText(EventBooking.buildLiveSummaryHtml(
                title, type, customer, admin, date, time, duration, guests, budget
        ));

        liveInviteHtmlLabel.setText(EventBooking.buildInvitationPreviewHtml(
                title, type, customer, date, time, guests, budget, inviteBurgundyTheme
        ));
    }

    private int parseBudget() {
        try {
            String cleaned = budgetField.getText().trim().replace(",", "").replace("₱", "");
            if (cleaned.isEmpty()) return 0;
            return Math.max(0, Integer.parseInt(cleaned));
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private boolean isValidBudgetInput() {
        String cleaned = budgetField.getText().trim().replace(",", "").replace("₱", "");
        if (cleaned.isEmpty()) return false;
        try {
            return Integer.parseInt(cleaned) >= 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private void submitBooking() {
        if (customerField.getText().trim().isEmpty() || eventTitleField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both Customer Full Name and Event Title.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!isValidBudgetInput()) {
            JOptionPane.showMessageDialog(this, "Please enter a valid non-negative numeric budget.", "Invalid Budget", JOptionPane.ERROR_MESSAGE);
            budgetField.requestFocusInWindow();
            return;
        }

        int budget = parseBudget();
        int guests = guestSlider.getValue();
        String id = "EV-" + (1000 + bookings.size());

        EventBooking booking = new EventBooking(
                id,
                eventTitleField.getText().trim(),
                eventTypeBox.getSelectedItem().toString(),
                customerField.getText().trim(),
                adminField.getText().trim(),
                dateField.getText().trim(),
                timeField.getText().trim(),
                durationBox.getSelectedItem().toString(),
                guests,
                budget
        );

        int margin = booking.getMargin();
        if (margin < 0) {
            int dialogResult = JOptionPane.showConfirmDialog(
                    this,
                    "This event is projected to run at a deficit of ₱" + String.format("%,d", Math.abs(margin)) + ". Proceed anyway?",
                    "Negative Margin Warning",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );
            if (dialogResult != JOptionPane.YES_OPTION) return;
        }

        bookings.add(booking);
        tableModel.addRow(booking.toTableRow());
        refreshAnalyticsMetrics();

        JOptionPane.showMessageDialog(
                this,
                new JLabel(booking.buildConfirmationPassHtml()),
                "Official Booking Pass — " + id,
                JOptionPane.PLAIN_MESSAGE
        );

        eventTitleField.setText("");
        updateLivePreviews();
        contentCardLayout.show(contentCardPanel, "SCHEDULED");
    }

    // ==================== SECTION B: SCHEDULED EVENTS LEDGER ====================
    private JPanel createScheduledSection() {
        JPanel panel = new JPanel(new BorderLayout(10, 16));
        panel.setBackground(ThemeStyle.PURE_WHITE);
        panel.setBorder(new EmptyBorder(20, 24, 20, 24));

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(ThemeStyle.PURE_WHITE);
        topBar.add(ThemeStyle.createSectionHeader(
                "Event Registry",
                "Scheduled Events Ledger",
                "Complete log of confirmed reservations, assigned halls, and projected net margins."
        ), BorderLayout.WEST);

        JButton removeBtn = new JButton("<html><b>✕ Remove Selected</b></html>");
        ThemeStyle.styleSecondaryButton(removeBtn);
        removeBtn.addActionListener(e -> {
            int row = ledgerTable.getSelectedRow();
            if (row < 0 || row >= bookings.size()) {
                JOptionPane.showMessageDialog(this, "Select a scheduled event row first.", "No Selection", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Remove reservation " + bookings.get(row).getId() + " from the ledger?",
                    "Confirm Removal",
                    JOptionPane.YES_NO_OPTION
            );
            if (confirm == JOptionPane.YES_OPTION) {
                bookings.remove(row);
                tableModel.removeRow(row);
                refreshAnalyticsMetrics();
            }
        });

        JButton inspectPassBtn = new JButton("<html><b>◈ Inspect Selected Pass</b></html>");
        ThemeStyle.stylePrimaryButton(inspectPassBtn);
        inspectPassBtn.addActionListener(e -> {
            int row = ledgerTable.getSelectedRow();
            if (row < 0 || row >= bookings.size()) {
                JOptionPane.showMessageDialog(this, "Select a scheduled event row first.", "No Selection", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            EventBooking selected = bookings.get(row);
            JOptionPane.showMessageDialog(
                    this,
                    new JLabel(selected.buildConfirmationPassHtml()),
                    "Booking Pass — " + selected.getId(),
                    JOptionPane.PLAIN_MESSAGE
            );
        });

        JPanel btnHolder = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 8));
        btnHolder.setBackground(ThemeStyle.PURE_WHITE);
        btnHolder.add(removeBtn);
        btnHolder.add(inspectPassBtn);
        topBar.add(btnHolder, BorderLayout.EAST);

        panel.add(topBar, BorderLayout.NORTH);

        String[] columns = {"ID", "Event", "Customer", "Date", "Guests", "Package", "Financials"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        ledgerTable = new JTable(tableModel);
        ledgerTable.setRowHeight(36);
        ledgerTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        ledgerTable.setFont(new Font("SansSerif", Font.PLAIN, 13));
        ledgerTable.setBackground(ThemeStyle.PURE_WHITE);
        ledgerTable.setForeground(ThemeStyle.CHARCOAL_TEXT);
        ledgerTable.setGridColor(ThemeStyle.BORDER_ROSE);
        ledgerTable.setSelectionBackground(ThemeStyle.BURGUNDY_PRIMARY);
        ledgerTable.setSelectionForeground(Color.WHITE);

        ledgerTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object val, boolean isSelected,
                                                           boolean hasFocus, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, val, isSelected, hasFocus, row, col);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? ThemeStyle.PURE_WHITE : ThemeStyle.SOFT_BLUSH);
                    c.setForeground(ThemeStyle.CHARCOAL_TEXT);
                }
                setBorder(new EmptyBorder(0, 10, 0, 10));
                return c;
            }
        });

        ledgerTable.getTableHeader().setBackground(ThemeStyle.BURGUNDY_PRIMARY);
        ledgerTable.getTableHeader().setForeground(ThemeStyle.GOLD_LIGHT);
        ledgerTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));

        JScrollPane scrollPane = new JScrollPane(ledgerTable);
        scrollPane.getViewport().setBackground(ThemeStyle.PURE_WHITE);
        scrollPane.setBorder(BorderFactory.createLineBorder(ThemeStyle.BURGUNDY_PRIMARY, 1));
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    // ==================== SECTION C: EXECUTIVE DATA ANALYTICS ====================
    private JPanel createAnalyticsSection() {
        JPanel root = new JPanel(new BorderLayout(0, 14));
        root.setBackground(ThemeStyle.PURE_WHITE);
        root.setBorder(new EmptyBorder(18, 22, 18, 22));

        // Top Bar with Sample Analytics Loader
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(ThemeStyle.PURE_WHITE);
        topBar.add(ThemeStyle.createSectionHeader(
                "Executive Data Analytics",
                "Revenue, Venue & Category Telemetry",
                "Real-time financial margins, venue allocation mix, and category profitability performance."
        ), BorderLayout.WEST);

        JButton loadSampleDatasetBtn = new JButton("<html><b>✦ Load Sample Dataset (5 Events)</b></html>");
        ThemeStyle.stylePrimaryButton(loadSampleDatasetBtn);
        loadSampleDatasetBtn.addActionListener(e -> populateSampleAnalyticsDataset());

        JPanel btnHolder = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 8));
        btnHolder.setBackground(ThemeStyle.PURE_WHITE);
        btnHolder.add(loadSampleDatasetBtn);
        topBar.add(btnHolder, BorderLayout.EAST);

        root.add(topBar, BorderLayout.NORTH);

        // Scrollable Analytics Body
        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setBackground(ThemeStyle.PURE_WHITE);

        // 1. 4-Card KPI Strip
        JPanel kpiGrid = new JPanel(new GridLayout(1, 4, 14, 0));
        kpiGrid.setOpaque(false);
        kpiGrid.setMaximumSize(new Dimension(Integer.MAX_VALUE, 112));

        statEventsVal = new JLabel("0");
        statEventsSub = new JLabel("0 profitable · 0 deficit");
        statRevenueVal = new JLabel("₱0");
        statRevenueSub = new JLabel("Avg: ₱0 / event");
        statProfitVal = new JLabel("₱0");
        statProfitSub = new JLabel("Overall Margin: 0.0%");
        statGuestsVal = new JLabel("0");
        statGuestsSub = new JLabel("Avg: 0 pax / event");

        kpiGrid.add(ThemeStyle.createStatCard("Total Bookings", statEventsVal, statEventsSub));
        kpiGrid.add(ThemeStyle.createStatCard("Gross Client Budget", statRevenueVal, statRevenueSub));
        kpiGrid.add(ThemeStyle.createStatCard("Projected Net Margin", statProfitVal, statProfitSub));
        kpiGrid.add(ThemeStyle.createStatCard("Cumulative Guests", statGuestsVal, statGuestsSub));

        body.add(kpiGrid);
        body.add(Box.createVerticalStrut(14));

        // 2. Interactive Visual Charts Row (Grouped Bar Chart + Venue Donut Chart)
        JPanel chartsRow = new JPanel(new GridLayout(1, 2, 16, 0));
        chartsRow.setOpaque(false);
        chartsRow.setPreferredSize(new Dimension(0, 270));
        chartsRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 285));

        barChartPanel = new CategoryBarChartPanel();
        donutChartPanel = new VenueDonutChartPanel();

        chartsRow.add(barChartPanel);
        chartsRow.add(donutChartPanel);

        body.add(chartsRow);
        body.add(Box.createVerticalStrut(14));

        // 3. Automated Telemetry Insights Banner
        JPanel insightCard = new JPanel(new BorderLayout(0, 6));
        insightCard.setBackground(ThemeStyle.SOFT_BLUSH);
        insightCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 4, 0, 0, ThemeStyle.BURGUNDY_PRIMARY),
                new EmptyBorder(10, 14, 10, 14)
        ));
        insightCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 95));

        JLabel insightHeader = new JLabel("<html><span style='color:#801830; font-size:10px;'><b>◈ AUTOMATED PORTFOLIO INSIGHTS</b></span></html>");
        analyticsInsightsLabel = new JLabel();
        insightCard.add(insightHeader, BorderLayout.NORTH);
        insightCard.add(analyticsInsightsLabel, BorderLayout.CENTER);

        body.add(insightCard);
        body.add(Box.createVerticalStrut(14));

        // 4. Category Profitability Breakdown Table
        JPanel tableCard = new JPanel(new BorderLayout(0, 8));
        tableCard.setBackground(ThemeStyle.PURE_WHITE);
        tableCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeStyle.BORDER_ROSE, 1),
                new EmptyBorder(12, 14, 12, 14)
        ));

        JLabel tableHeader = new JLabel("<html><span style='color:#801830; font-size:11px;'><b>▤ PROFITABILITY BREAKDOWN BY EVENT CATEGORY</b></span></html>");
        tableCard.add(tableHeader, BorderLayout.NORTH);

        String[] catCols = {"Event Category", "Bookings", "Total Guests", "Gross Budget", "Direct Costs", "Net Margin", "Margin %"};
        categoryTableModel = new DefaultTableModel(catCols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable catTable = new JTable(categoryTableModel);
        catTable.setRowHeight(30);
        catTable.setFont(new Font("SansSerif", Font.PLAIN, 12));
        catTable.setBackground(ThemeStyle.PURE_WHITE);
        catTable.setForeground(ThemeStyle.CHARCOAL_TEXT);
        catTable.setGridColor(ThemeStyle.BORDER_ROSE);
        catTable.getTableHeader().setBackground(ThemeStyle.BURGUNDY_PRIMARY);
        catTable.getTableHeader().setForeground(ThemeStyle.GOLD_LIGHT);
        catTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 11));

        catTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object val, boolean isSelected,
                                                           boolean hasFocus, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, val, isSelected, hasFocus, row, col);
                c.setBackground(row % 2 == 0 ? ThemeStyle.PURE_WHITE : ThemeStyle.SOFT_BLUSH);
                c.setForeground(ThemeStyle.CHARCOAL_TEXT);
                if (col == 5 || col == 6) {
                    String s = val != null ? val.toString() : "";
                    if (s.startsWith("-")) c.setForeground(ThemeStyle.LOSS_RED);
                    else if (!s.equals("₱0") && !s.equals("0.0%")) c.setForeground(ThemeStyle.PROFIT_GREEN);
                }
                setHorizontalAlignment(col >= 1 ? SwingConstants.RIGHT : SwingConstants.LEFT);
                setBorder(new EmptyBorder(0, 8, 0, 8));
                return c;
            }
        });

        JScrollPane catScroll = new JScrollPane(catTable);
        catScroll.setPreferredSize(new Dimension(0, 182));
        catScroll.getViewport().setBackground(ThemeStyle.PURE_WHITE);
        catScroll.setBorder(BorderFactory.createLineBorder(ThemeStyle.BORDER_ROSE, 1));
        tableCard.add(catScroll, BorderLayout.CENTER);

        body.add(tableCard);

        JScrollPane mainScroll = new JScrollPane(body);
        mainScroll.setBorder(null);
        mainScroll.getViewport().setBackground(ThemeStyle.PURE_WHITE);
        mainScroll.getVerticalScrollBar().setUnitIncrement(16);

        root.add(mainScroll, BorderLayout.CENTER);
        return root;
    }

    private void populateSampleAnalyticsDataset() {
        Object[][] samples = {
                {"The Crimson Rose Vows", "Wedding", "Isabella & Marco Reyes", "Admin Elena Vance", "2026-12-14", "16:00", "6 Hours", 220, 380000},
                {"Athena's 18th Starlight Debut", "Birthday / Debut", "Sophia Mercado", "Admin Elena Vance", "2026-12-19", "18:30", "6 Hours", 160, 240000},
                {"FinTech Asia Leadership Forum", "Corporate Summit", "Nexus Ventures Inc.", "Admin Julian Cruz", "2027-01-12", "09:00", "8 Hours", 420, 520000},
                {"Symphony Under the Chandeliers", "Concert / Show", "Manila Arts Collective", "Admin Julian Cruz", "2027-01-24", "20:00", "4 Hours", 680, 750000},
                {"Annual Heritage Charity Ball", "Gala Dinner", "Aurelia Foundation", "Admin Elena Vance", "2027-02-06", "19:00", "6 Hours", 250, 410000}
        };

        for (Object[] s : samples) {
            String id = "EV-" + (1000 + bookings.size());
            EventBooking b = new EventBooking(
                    id,
                    (String) s[0],
                    (String) s[1],
                    (String) s[2],
                    (String) s[3],
                    (String) s[4],
                    (String) s[5],
                    (String) s[6],
                    (Integer) s[7],
                    (Integer) s[8]
            );
            bookings.add(b);
            tableModel.addRow(b.toTableRow());
        }

        refreshAnalyticsMetrics();
    }

    private void refreshAnalyticsMetrics() {
        int count = bookings.size();
        int totalGuests = 0;
        int totalRevenue = 0;
        int totalProfit = 0;
        int profitableCount = 0;
        int deficitCount = 0;

        for (EventBooking b : bookings) {
            totalGuests += b.getGuests();
            totalRevenue += b.getBudget();
            int m = b.getMargin();
            totalProfit += m;
            if (m >= 0) profitableCount++;
            else deficitCount++;
        }

        int avgBudget = count > 0 ? totalRevenue / count : 0;
        int avgGuests = count > 0 ? totalGuests / count : 0;
        double overallMarginPct = totalRevenue > 0 ? ((double) totalProfit / totalRevenue) * 100.0 : 0.0;

        statEventsVal.setText(String.valueOf(count));
        statEventsSub.setText(profitableCount + " profitable · " + deficitCount + " deficit");

        statRevenueVal.setText("₱" + String.format("%,d", totalRevenue));
        statRevenueSub.setText("Avg: ₱" + String.format("%,d", avgBudget) + " / event");

        statProfitVal.setText((totalProfit < 0 ? "-₱" : "₱") + String.format("%,d", Math.abs(totalProfit)));
        statProfitVal.setForeground(totalProfit < 0 ? ThemeStyle.LOSS_RED : ThemeStyle.PROFIT_GREEN);
        statProfitSub.setText(String.format("Overall Margin: %.1f%%", overallMarginPct));

        statGuestsVal.setText(String.format("%,d", totalGuests));
        statGuestsSub.setText("Avg: " + String.format("%,d", avgGuests) + " pax / event");

        // Update Category Profitability Table
        Map<String, EventBooking.CategoryStats> catStats = EventBooking.computeCategoryBreakdown(bookings);
        categoryTableModel.setRowCount(0);
        for (EventBooking.CategoryStats cs : catStats.values()) {
            String marginStr = (cs.margin < 0 ? "-₱" : "₱") + String.format("%,d", Math.abs(cs.margin));
            String pctStr = String.format("%.1f%%", cs.getMarginPercent());
            categoryTableModel.addRow(new Object[]{
                    cs.category,
                    cs.count,
                    String.format("%,d", cs.guests),
                    "₱" + String.format("%,d", cs.revenue),
                    "₱" + String.format("%,d", cs.expenses),
                    marginStr,
                    pctStr
            });
        }

        // Update Charts & Automated Insights
        analyticsInsightsLabel.setText(EventBooking.buildAnalyticsInsightsHtml(bookings));
        barChartPanel.setData(catStats);
        donutChartPanel.setData(EventBooking.computeVenueCounts(bookings), count);
    }

    // ==================== CUSTOM JAVA2D GROUPED BAR CHART ====================
    private static class CategoryBarChartPanel extends JPanel {
        private Map<String, EventBooking.CategoryStats> statsMap;

        public CategoryBarChartPanel() {
            setBackground(ThemeStyle.PURE_WHITE);
            setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(ThemeStyle.BORDER_ROSE, 1),
                    new EmptyBorder(12, 14, 12, 14)
            ));
        }

        public void setData(Map<String, EventBooking.CategoryStats> map) {
            this.statsMap = map;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            // Title & Legend
            g2.setFont(new Font("SansSerif", Font.BOLD, 11));
            g2.setColor(ThemeStyle.BURGUNDY_PRIMARY);
            g2.drawString("◈ REVENUE VS. DIRECT COST BY CATEGORY", 14, 22);

            drawLegendItem(g2, w - 215, 13, ThemeStyle.BURGUNDY_PRIMARY, "Budget");
            drawLegendItem(g2, w - 145, 13, ThemeStyle.BURGUNDY_SOFT, "Cost");
            drawLegendItem(g2, w - 85, 13, ThemeStyle.PROFIT_GREEN, "Margin");

            int left = 56;
            int right = w - 18;
            int top = 40;
            int bottom = h - 36;
            int chartW = Math.max(10, right - left);
            int chartH = Math.max(10, bottom - top);

            // Determine max scale
            int maxVal = 100000;
            if (statsMap != null) {
                for (EventBooking.CategoryStats cs : statsMap.values()) {
                    maxVal = Math.max(maxVal, Math.max(cs.revenue, cs.expenses));
                }
            }

            // Horizontal Gridlines & Y-Axis Labels
            g2.setFont(new Font("SansSerif", Font.PLAIN, 10));
            for (int i = 0; i <= 4; i++) {
                int y = bottom - (chartH * i / 4);
                g2.setColor(new Color(242, 228, 232));
                g2.drawLine(left, y, right, y);

                int tickVal = (maxVal * i) / 4;
                g2.setColor(ThemeStyle.MUTED_TEXT);
                g2.drawString("₱" + (tickVal / 1000) + "k", 10, y + 4);
            }

            if (statsMap == null || statsMap.isEmpty()) {
                g2.dispose();
                return;
            }

            String[] shortLabels = {"Wedding", "Birthday", "Corporate", "Concert", "Gala"};
            int n = EventBooking.EVENT_CATEGORIES.length;
            int groupW = chartW / n;
            int barW = Math.max(8, Math.min(18, (groupW - 22) / 3));

            for (int i = 0; i < n; i++) {
                String cat = EventBooking.EVENT_CATEGORIES[i];
                EventBooking.CategoryStats cs = statsMap.get(cat);
                int groupCenterX = left + i * groupW + groupW / 2;
                int startX = groupCenterX - (barW * 3 + 6) / 2;

                if (cs != null) {
                    int revH = (int) ((double) cs.revenue / maxVal * chartH);
                    int expH = (int) ((double) cs.expenses / maxVal * chartH);
                    int marH = (int) ((double) Math.abs(cs.margin) / maxVal * chartH);

                    // Budget Bar
                    g2.setColor(ThemeStyle.BURGUNDY_PRIMARY);
                    g2.fillRoundRect(startX, bottom - revH, barW, revH, 4, 4);

                    // Direct Cost Bar
                    g2.setColor(ThemeStyle.BURGUNDY_SOFT);
                    g2.fillRoundRect(startX + barW + 3, bottom - expH, barW, expH, 4, 4);

                    // Margin Bar
                    g2.setColor(cs.margin < 0 ? ThemeStyle.LOSS_RED : ThemeStyle.PROFIT_GREEN);
                    g2.fillRoundRect(startX + (barW + 3) * 2, bottom - marH, barW, marH, 4, 4);
                }

                // Category Label
                g2.setColor(ThemeStyle.CHARCOAL_TEXT);
                g2.setFont(new Font("SansSerif", Font.BOLD, 10));
                FontMetrics fm = g2.getFontMetrics();
                String lbl = shortLabels[i];
                g2.drawString(lbl, groupCenterX - fm.stringWidth(lbl) / 2, bottom + 16);
            }

            g2.dispose();
        }

        private void drawLegendItem(Graphics2D g2, int x, int y, Color col, String text) {
            g2.setColor(col);
            g2.fillRoundRect(x, y, 9, 9, 3, 3);
            g2.setColor(ThemeStyle.MUTED_TEXT);
            g2.setFont(new Font("SansSerif", Font.PLAIN, 10));
            g2.drawString(text, x + 13, y + 9);
        }
    }

    // ==================== CUSTOM JAVA2D VENUE UTILIZATION DONUT CHART ====================
    private static class VenueDonutChartPanel extends JPanel {
        private Map<String, Integer> venueCounts;
        private int totalBookings = 0;

        public VenueDonutChartPanel() {
            setBackground(ThemeStyle.PURE_WHITE);
            setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(ThemeStyle.BORDER_ROSE, 1),
                    new EmptyBorder(12, 14, 12, 14)
            ));
        }

        public void setData(Map<String, Integer> counts, int total) {
            this.venueCounts = counts;
            this.totalBookings = total;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setFont(new Font("SansSerif", Font.BOLD, 11));
            g2.setColor(ThemeStyle.BURGUNDY_PRIMARY);
            g2.drawString("◈ VENUE ALLOCATION & CAPACITY MIX", 14, 22);

            int diameter = Math.min(155, getHeight() - 75);
            int cx = 32;
            int cy = (getHeight() - diameter) / 2 + 10;

            Color[] sliceColors = {
                    ThemeStyle.BURGUNDY_PRIMARY,
                    ThemeStyle.GOLD_ACCENT,
                    ThemeStyle.BURGUNDY_SOFT
            };

            if (totalBookings == 0 || venueCounts == null) {
                g2.setColor(new Color(242, 228, 232));
                g2.setStroke(new BasicStroke(22f));
                g2.draw(new Arc2D.Double(cx + 12, cy + 12, diameter - 24, diameter - 24, 0, 360, Arc2D.OPEN));
            } else {
                double startAngle = 90.0;
                for (int i = 0; i < EventBooking.VENUE_NAMES.length; i++) {
                    String venue = EventBooking.VENUE_NAMES[i];
                    int count = venueCounts.getOrDefault(venue, 0);
                    double extent = -((double) count / totalBookings) * 360.0;
                    g2.setColor(sliceColors[i]);
                    g2.setStroke(new BasicStroke(22f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_ROUND));
                    g2.draw(new Arc2D.Double(cx + 12, cy + 12, diameter - 24, diameter - 24, startAngle, extent, Arc2D.OPEN));
                    startAngle += extent;
                }
            }

            // Center Donut Label
            g2.setColor(ThemeStyle.CHARCOAL_TEXT);
            g2.setFont(new Font("Serif", Font.BOLD, 22));
            String centerNum = String.valueOf(totalBookings);
            FontMetrics fmNum = g2.getFontMetrics();
            g2.drawString(centerNum, cx + diameter / 2 - fmNum.stringWidth(centerNum) / 2, cy + diameter / 2 + 4);

            g2.setColor(ThemeStyle.MUTED_TEXT);
            g2.setFont(new Font("SansSerif", Font.PLAIN, 9));
            String sub = "EVENTS";
            FontMetrics fmSub = g2.getFontMetrics();
            g2.drawString(sub, cx + diameter / 2 - fmSub.stringWidth(sub) / 2, cy + diameter / 2 + 17);

            // Right Side Breakdown Bars
            int listX = cx + diameter + 24;
            int listW = Math.max(120, getWidth() - listX - 18);
            int rowY = cy + 6;

            for (int i = 0; i < EventBooking.VENUE_NAMES.length; i++) {
                String venue = EventBooking.VENUE_NAMES[i];
                int count = venueCounts != null ? venueCounts.getOrDefault(venue, 0) : 0;
                double pct = totalBookings > 0 ? ((double) count / totalBookings) * 100.0 : 0.0;

                g2.setColor(sliceColors[i]);
                g2.fillRoundRect(listX, rowY, 10, 10, 3, 3);

                g2.setColor(ThemeStyle.CHARCOAL_TEXT);
                g2.setFont(new Font("SansSerif", Font.BOLD, 11));
                g2.drawString(venue, listX + 16, rowY + 9);

                g2.setColor(ThemeStyle.MUTED_TEXT);
                g2.setFont(new Font("SansSerif", Font.PLAIN, 10));
                g2.drawString(String.format("%d booking%s (%.0f%%)", count, count == 1 ? "" : "s", pct), listX + 16, rowY + 23);

                // Progress bar track
                g2.setColor(ThemeStyle.SOFT_BLUSH);
                g2.fillRoundRect(listX + 16, rowY + 28, listW - 16, 6, 3, 3);

                int fillW = (int) ((listW - 16) * (pct / 100.0));
                g2.setColor(sliceColors[i]);
                g2.fillRoundRect(listX + 16, rowY + 28, fillW, 6, 3, 3);

                rowY += 48;
            }

            g2.dispose();
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            UIManager.put("TabbedPane.selected", ThemeStyle.PURE_WHITE);
            UIManager.put("TabbedPane.contentAreaColor", ThemeStyle.PURE_WHITE);
            UIManager.put("TabbedPane.focus", new Color(0, 0, 0, 0));
            UIManager.put("OptionPane.background", ThemeStyle.PURE_WHITE);
            UIManager.put("Panel.background", ThemeStyle.PURE_WHITE);
        } catch (Exception e) {
            e.printStackTrace();
        }
        SwingUtilities.invokeLater(() -> new EventPlusApp().setVisible(true));
    }
}
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.time.*;
import java.time.temporal.ChronoUnit;

public class HotelManagementSystem {

    JFrame frame;
    CardLayout card;
    JPanel mainPanel;

    JTextField userField, guestNameField, phoneField;
    JTextField checkInField, checkOutField;
    JTextField serviceField, serviceAmountField;
    JPasswordField passField;

    JTextArea billArea;

    double roomPrice = 2000;
    double serviceTotal = 0;
    long totalNights = 0;
    
    // Track unlimited services
    StringBuilder serviceList = new StringBuilder();

    // Professional Theme Colors
    Color bgColor = new Color(240, 248, 255);        
    Color panelColor = new Color(255, 255, 255);     
    Color btnColor = new Color(41, 128, 185);        
    Color demoBtnColor = new Color(39, 174, 96);     
    Color headerColor = new Color(44, 62, 80);       

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HotelManagementSystem().createUI());
    }

    public void createUI() {
        frame = new JFrame("Hotel Management System - Unlimited Services Demo");
        frame.setSize(850, 650);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        card = new CardLayout();
        mainPanel = new JPanel(card);

        mainPanel.add(loginPanel(), "login");
        mainPanel.add(dashboardPanel(), "dashboard");
        mainPanel.add(reservationPanel(), "reservation");
        mainPanel.add(servicePanel(), "service");
        mainPanel.add(billPanel(), "bill");

        frame.add(mainPanel);
        frame.setVisible(true);
    }

    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    // ===== LOGIN PANEL =====
    private JPanel loginPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(bgColor);
        JPanel box = new JPanel();
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        box.setBackground(panelColor);
        box.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(210, 210, 210)),
            BorderFactory.createEmptyBorder(40, 50, 40, 50)
        ));

        JLabel title = new JLabel("SYSTEM LOGIN");
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));

        userField = new JTextField("admin", 15);
        passField = new JPasswordField("1234", 15);
        userField.setMaximumSize(new Dimension(300, 35));
        passField.setMaximumSize(new Dimension(300, 35));

        JButton loginBtn = createButton("LOGIN", btnColor);
        loginBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginBtn.setMaximumSize(new Dimension(300, 40));
        loginBtn.addActionListener(e -> card.show(mainPanel, "dashboard"));

        box.add(title);
        box.add(Box.createRigidArea(new Dimension(0, 20)));
        box.add(new JLabel("Username:")); box.add(userField);
        box.add(Box.createRigidArea(new Dimension(0, 10)));
        box.add(new JLabel("Password:")); box.add(passField);
        box.add(Box.createRigidArea(new Dimension(0, 25)));
        box.add(loginBtn);
        panel.add(box);
        return panel;
    }

    // ===== DASHBOARD PANEL =====
    private JPanel dashboardPanel() {
        JPanel panel = new JPanel(new GridLayout(4,1,20,20));
        panel.setBackground(bgColor);
        panel.setBorder(BorderFactory.createEmptyBorder(80,200,80,200));

        panel.add(createNavButton("New Reservation / Check-In", "reservation"));
        panel.add(createNavButton("Add Extra Service", "service"));
        panel.add(createNavButton("Check-Out & Generate Bill", "bill"));
        panel.add(createNavButton("Logout", "login"));
        return panel;
    }

    private JButton createNavButton(String text, String cardName) {
        JButton btn = createButton(text, btnColor);
        btn.addActionListener(e -> card.show(mainPanel, cardName));
        return btn;
    }

    // ===== RESERVATION PANEL =====
    private JPanel reservationPanel() {
        JPanel panel = createFormPanel("Guest Reservation");
        guestNameField = new JTextField();
        phoneField = new JTextField();
        checkInField = new JTextField(LocalDate.now().toString());
        checkOutField = new JTextField(LocalDate.now().plusDays(3).toString());

        JButton demoBtn = createButton("Fill Demo Guest", demoBtnColor);
        demoBtn.addActionListener(e -> {
            guestNameField.setText("John Doe");
            phoneField.setText("+1 234 567 890");
        });

        JButton saveBtn = createButton("Confirm Check-In", btnColor);
        saveBtn.addActionListener(e -> {
            try {
                totalNights = ChronoUnit.DAYS.between(LocalDate.parse(checkInField.getText()), LocalDate.parse(checkOutField.getText()));
                JOptionPane.showMessageDialog(frame, "Guest Registered Successfully for " + totalNights + " Nights!");
            } catch(Exception ex) { JOptionPane.showMessageDialog(frame, "Invalid Date Format!"); }
        });

        panel.add(new JLabel("Guest Name:")); panel.add(guestNameField);
        panel.add(new JLabel("Phone Number:")); panel.add(phoneField);
        panel.add(new JLabel("Check-In:")); panel.add(checkInField);
        panel.add(new JLabel("Check-Out:")); panel.add(checkOutField);
        panel.add(demoBtn); panel.add(saveBtn);
        panel.add(new JLabel("")); 
        
        JButton backBtn = createButton("Back", Color.GRAY);
        backBtn.addActionListener(e -> card.show(mainPanel, "dashboard"));
        panel.add(backBtn);
        
        return wrap(panel);
    }

    // ===== SERVICE PANEL (UNLIMITED) =====
    private JPanel servicePanel() {
        JPanel panel = createFormPanel("Add Extra Services (Unlimited)");
        serviceField = new JTextField();
        serviceAmountField = new JTextField();

        JButton addBtn = createButton("Add Service", btnColor);
        addBtn.addActionListener(e -> {
            try {
                double amt = Double.parseDouble(serviceAmountField.getText());
                String sName = serviceField.getText().isEmpty() ? "Service" : serviceField.getText();
                serviceTotal += amt;
                // Append each service to the list
                serviceList.append(String.format(" - %-20s : %10.2f USD\n", sName, amt));
                
                JOptionPane.showMessageDialog(frame, sName + " added to bill.");
                serviceField.setText("");
                serviceAmountField.setText("");
            } catch(Exception ex) { JOptionPane.showMessageDialog(frame, "Invalid Amount!"); }
        });

        JButton demoServiceBtn = createButton("Fill Demo Service", demoBtnColor);
        demoServiceBtn.addActionListener(e -> {
            serviceField.setText("Dinner/Spa/Laundry");
            serviceAmountField.setText("150");
        });

        panel.add(new JLabel("Service Type:")); panel.add(serviceField);
        panel.add(new JLabel("Charge Amount:")); panel.add(serviceAmountField);
        panel.add(demoServiceBtn); panel.add(addBtn);
        panel.add(new JLabel(""));
        
        JButton backBtn = createButton("Back", Color.GRAY);
        backBtn.addActionListener(e -> card.show(mainPanel, "dashboard"));
        panel.add(backBtn);
        
        return wrap(panel);
    }

    // ===== BILL PANEL =====
    private JPanel billPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        billArea = new JTextArea();
        billArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        billArea.setEditable(false);
        
        JButton generateBtn = createButton("Generate Final Invoice", btnColor);
        generateBtn.addActionListener(e -> {
            double roomTotal = totalNights * roomPrice;
            double tax = (roomTotal + serviceTotal) * 0.10;
            double grandTotal = roomTotal + serviceTotal + tax;

            billArea.setText(
                "====================================================\n"+
                "              HOTEL MANAGEMENT SYSTEM               \n"+
                "                 FINAL TAX INVOICE                  \n"+
                "====================================================\n"+
                "Guest: " + guestNameField.getText() + " | Phone: " + phoneField.getText() + "\n"+
                "Stay : " + totalNights + " Night(s) @ " + roomPrice + " /night\n"+
                "----------------------------------------------------\n"+
                "ADDITIONAL SERVICES RENDERED:\n" + 
                (serviceList.length() > 0 ? serviceList.toString() : " No extra services requested.\n") +
                "----------------------------------------------------\n"+
                String.format("Room Total      : %10.2f\n", roomTotal) +
                String.format("Service Total   : %10.2f\n", serviceTotal) +
                String.format("Tax (10%%)       : %10.2f\n", tax) +
                "----------------------------------------------------\n"+
                String.format("GRAND TOTAL     : %10.2f\n", grandTotal) +
                "====================================================\n"+
                "            Thank You For Staying With Us!          "
            );
        });

        JButton resetBtn = createButton("New Guest (Reset)", new Color(192, 57, 43));
        resetBtn.addActionListener(e -> {
            serviceTotal = 0;
            serviceList.setLength(0); // Clear the string builder
            billArea.setText("");
            guestNameField.setText("");
            phoneField.setText("");
            JOptionPane.showMessageDialog(frame, "System cleared for next guest.");
        });

        JPanel btnPanel = new JPanel();
        btnPanel.add(generateBtn);
        btnPanel.add(resetBtn);
        
        JButton backBtn = createButton("Back", Color.GRAY);
        backBtn.addActionListener(e -> card.show(mainPanel, "dashboard"));
        btnPanel.add(backBtn);

        panel.add(new JScrollPane(billArea), BorderLayout.CENTER);
        panel.add(btnPanel, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createFormPanel(String titleText) {
        JPanel panel = new JPanel(new GridLayout(6,2,15,15));
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(headerColor), titleText));
        panel.setBackground(panelColor);
        return panel;
    }

    private JPanel wrap(JPanel panel) {
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(bgColor);
        wrapper.add(panel);
        return wrapper;
    }
}
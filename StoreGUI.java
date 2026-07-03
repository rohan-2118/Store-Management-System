import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

public class StoreGUI {
    private ArrayList<Store> stores = new ArrayList<>();
    private JFrame frame, departmentFrame, retailerFrame, popUpFrame;
    private JButton popUpButton, addRetailerButton, retailerAddBackButton, retailerLoyaltyPointButton, 
                   addDepartmentButton, departmentAddBackButton, departmentCalculateDiscountPriceButton, 
                   RemoveProductButton, DisplayButton, Clearbutton;
    private JLabel headLabel;
    private JPanel departmentPanel, retailerPanel, framePanel;
    
    // Department UI components
    private JLabel depratmentStoreIdLabel, depratmentStoreNameLabel, depratmentLocationLabel, 
                   depratmentOpeningHourLabel, depratmentTotalSalesLabel, depratmentTotalDiscountLabel, 
                   depratmentProductNameLabel, depratmentMarkedPriceLabel, depratmentSellingPriceLabel, 
                   depratmentDiscountAmountLabel;
    private JTextField depratmentStoreIdTextField, depratmentStoreNameTextField, depratmentLocationTextField, 
                       depratmentOpeningHourTextField, depratmentTotalSalesTextField, depratmentTotalDiscountTextField, 
                       depratmentProductNameTextField, depratmentMarkedPriceTextField, depratmentSellingPriceTextField, 
                       depratmentDiscountAmountTextField;
    private JCheckBox departmentIsInSalesBox;
    
    private List<String> departmentList = new ArrayList<>();
    private List<String> retailerList = new ArrayList<>();

    // Retailer UI components
    private JLabel retailerStoreIdLabel, retailerStoreNameLabel, retailerLocationLabel, retailerOpeningHourLabel, 
                   retailerTotalSalesLabel, retailerTotalDiscountLabel, retailerVatInclusivePriceLabel, 
                   retailerLoyaltyPointLabel;
    private JTextField retailerStoreIdTextField, retailerStoreNameTextField, retailerLocationTextField, 
                       retailerOpeningHourTextField, retailerTotalSalesTextField, retailerTotalDiscountTextField, 
                       retailerVatInclusivePriceTextField, retailerLoyaltyPointTextField;
    private JCheckBox retailerIsPaymentOnlineBox;
    private JComboBox<String> retailerPurchasedYearBox;
    
    public StoreGUI() {
        frame = new JFrame("Rohan Chaurasiya 23056553");
        frame.setSize(1800, 1600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        
        // Set background color
        frame.getContentPane().setBackground(new Color(240, 248, 255));
        
        headLabel = new JLabel("Chaurasiya Brother's DataBase Management System");
        headLabel.setFont(new Font("Arial", Font.BOLD, 24));
        headLabel.setBounds(520, 60, 600, 30);
        frame.add(headLabel);
        
        popUpButton = createStyledButton("Welcome to Our Store", 630, 400, 400, 40);
        popUpButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                popUp();
            }
        });
        frame.add(popUpButton);
        
        // Add footer label
        JLabel footerLabel = new JLabel("© 2024 Rohan Chaurasiya - All Rights Reserved");
        footerLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        footerLabel.setBounds(700, 600, 500, 20);
        frame.add(footerLabel);
        
        frame.setVisible(true);
    }
    
    // Helper method to create styled buttons with hover effects
    private JButton createStyledButton(String text, int x, int y, int width, int height) {
        JButton button = new JButton(text);
        button.setBounds(x, y, width, height);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(new Color(70, 130, 180));
        button.setForeground(Color.BLACK); // Changed to black font color
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createRaisedBevelBorder());
        
        // Add hover effect
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(100, 149, 237));
                button.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(70, 130, 180));
                button.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            }
        });
        
        return button;
    }
    
    private void popUp() {
        popUpFrame = new JFrame("Please Select The Option");
        popUpFrame.setSize(450, 250);
        popUpFrame.setLayout(null);
        popUpFrame.getContentPane().setBackground(new Color(245, 245, 220));
        
        addDepartmentButton = createStyledButton("Department", 120, 40, 200, 30);
        addDepartmentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                departmentFrame();
                popUpFrame.dispose();
            }
        });
        popUpFrame.add(addDepartmentButton);
        
        addRetailerButton = createStyledButton("Retailer", 120, 90, 200, 30);
        addRetailerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                retailerFrame();
                popUpFrame.dispose();
            }
        });
        popUpFrame.add(addRetailerButton);
        
        JButton closeButton = createStyledButton("Close", 120, 140, 200, 30);
        closeButton.addActionListener(e -> popUpFrame.dispose());
        popUpFrame.add(closeButton);
        
        popUpFrame.setLocationRelativeTo(frame);
        popUpFrame.setVisible(true);
    }
    
    private void departmentFrame() {
        departmentFrame = new JFrame("Department Store Management");
        departmentFrame.setSize(950, 850);
        departmentFrame.setFont(new Font("Arial", Font.BOLD, 16));
        departmentFrame.setLayout(null);
        departmentFrame.getContentPane().setBackground(new Color(230, 240, 250));
        
        // Title label
        JLabel titleLabel = new JLabel("Department Store Information");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setBounds(300, 15, 300, 30);
        departmentFrame.add(titleLabel);
        
        // Create input panel with background color
        JPanel inputPanel = new JPanel(null);
        inputPanel.setBounds(30, 60, 800, 600);
        inputPanel.setBackground(new Color(220, 230, 245));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Enter Department Details"));
        
        // Components for the department frame
        depratmentStoreIdLabel = new JLabel("Store ID: ");
        depratmentStoreIdLabel.setBounds(30, 30, 140, 35);
        depratmentStoreIdLabel.setFont(new Font("Arial", Font.BOLD, 14));
        depratmentStoreIdTextField = new JTextField();
        depratmentStoreIdTextField.setBounds(180, 30, 180, 35);
        depratmentStoreIdTextField.setFont(new Font("Arial", Font.PLAIN, 14));
        inputPanel.add(depratmentStoreIdLabel);
        inputPanel.add(depratmentStoreIdTextField);
        
        depratmentStoreNameLabel = new JLabel("Store Name: ");
        depratmentStoreNameLabel.setBounds(30, 70, 140, 35);
        depratmentStoreNameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        depratmentStoreNameTextField = new JTextField();
        depratmentStoreNameTextField.setBounds(180, 70, 180, 35);
        depratmentStoreNameTextField.setFont(new Font("Arial", Font.PLAIN, 14));
        inputPanel.add(depratmentStoreNameLabel);
        inputPanel.add(depratmentStoreNameTextField);
        
        depratmentLocationLabel = new JLabel("Location: ");
        depratmentLocationLabel.setBounds(30, 110, 140, 35);
        depratmentLocationLabel.setFont(new Font("Arial", Font.BOLD, 14));
        depratmentLocationTextField = new JTextField();
        depratmentLocationTextField.setBounds(180, 110, 180, 35);
        depratmentLocationTextField.setFont(new Font("Arial", Font.PLAIN, 14));
        inputPanel.add(depratmentLocationLabel);
        inputPanel.add(depratmentLocationTextField);
        
        depratmentOpeningHourLabel = new JLabel("Opening Hour: ");
        depratmentOpeningHourLabel.setBounds(30, 150, 140, 35);
        depratmentOpeningHourLabel.setFont(new Font("Arial", Font.BOLD, 14));
        depratmentOpeningHourTextField = new JTextField();
        depratmentOpeningHourTextField.setBounds(180, 150, 180, 35);
        depratmentOpeningHourTextField.setFont(new Font("Arial", Font.PLAIN, 14));
        inputPanel.add(depratmentOpeningHourLabel);
        inputPanel.add(depratmentOpeningHourTextField);
        
        depratmentTotalSalesLabel = new JLabel("Total Sales: ");
        depratmentTotalSalesLabel.setBounds(30, 190, 140, 35);
        depratmentTotalSalesLabel.setFont(new Font("Arial", Font.BOLD, 14));
        depratmentTotalSalesTextField = new JTextField();
        depratmentTotalSalesTextField.setBounds(180, 190, 180, 35);
        depratmentTotalSalesTextField.setFont(new Font("Arial", Font.PLAIN, 14));
        inputPanel.add(depratmentTotalSalesLabel);
        inputPanel.add(depratmentTotalSalesTextField);
        
        depratmentTotalDiscountLabel = new JLabel("Total Discount: ");
        depratmentTotalDiscountLabel.setBounds(30, 230, 140, 35);
        depratmentTotalDiscountLabel.setFont(new Font("Arial", Font.BOLD, 14));
        depratmentTotalDiscountTextField = new JTextField();
        depratmentTotalDiscountTextField.setBounds(180, 230, 180, 35);
        depratmentTotalDiscountTextField.setFont(new Font("Arial", Font.PLAIN, 14));
        inputPanel.add(depratmentTotalDiscountLabel);
        inputPanel.add(depratmentTotalDiscountTextField);
        
        depratmentProductNameLabel = new JLabel("Product Name: ");
        depratmentProductNameLabel.setBounds(30, 270, 140, 35);
        depratmentProductNameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        depratmentProductNameTextField = new JTextField();
        depratmentProductNameTextField.setBounds(180, 270, 180, 35);
        depratmentProductNameTextField.setFont(new Font("Arial", Font.PLAIN, 14));
        inputPanel.add(depratmentProductNameLabel);
        inputPanel.add(depratmentProductNameTextField);
        
        depratmentMarkedPriceLabel = new JLabel("Marked Price: ");
        depratmentMarkedPriceLabel.setBounds(30, 310, 140, 35);
        depratmentMarkedPriceLabel.setFont(new Font("Arial", Font.BOLD, 14));
        depratmentMarkedPriceTextField = new JTextField();
        depratmentMarkedPriceTextField.setBounds(180, 310, 180, 35);
        depratmentMarkedPriceTextField.setFont(new Font("Arial", Font.PLAIN, 14));
        inputPanel.add(depratmentMarkedPriceLabel);
        inputPanel.add(depratmentMarkedPriceTextField);
        
        depratmentSellingPriceLabel = new JLabel("Selling Price: ");
        depratmentSellingPriceLabel.setBounds(30, 350, 140, 35);
        depratmentSellingPriceLabel.setFont(new Font("Arial", Font.BOLD, 14));
        depratmentSellingPriceTextField = new JTextField();
        depratmentSellingPriceTextField.setBounds(180, 350, 180, 35);
        depratmentSellingPriceTextField.setFont(new Font("Arial", Font.PLAIN, 14));
        inputPanel.add(depratmentSellingPriceLabel);
        inputPanel.add(depratmentSellingPriceTextField);
        
        depratmentDiscountAmountLabel = new JLabel("Discount Amount: ");
        depratmentDiscountAmountLabel.setBounds(30, 390, 140, 35);
        depratmentDiscountAmountLabel.setFont(new Font("Arial", Font.BOLD, 14));
        depratmentDiscountAmountTextField = new JTextField();
        depratmentDiscountAmountTextField.setBounds(180, 390, 180, 35);
        depratmentDiscountAmountTextField.setFont(new Font("Arial", Font.PLAIN, 14));
        depratmentDiscountAmountTextField.setEditable(false);
        inputPanel.add(depratmentDiscountAmountLabel);
        inputPanel.add(depratmentDiscountAmountTextField);
        
        departmentIsInSalesBox = new JCheckBox("Is In Sales");
        departmentIsInSalesBox.setBounds(30, 440, 150, 35);
        departmentIsInSalesBox.setFont(new Font("Arial", Font.BOLD, 14));
        inputPanel.add(departmentIsInSalesBox);
        
        departmentFrame.add(inputPanel);
        
        // Button panel
        JPanel buttonPanel = new JPanel(null);
        buttonPanel.setBounds(30, 670, 800, 50);
        buttonPanel.setBackground(new Color(230, 240, 250));
        
        addDepartmentButton = createStyledButton("Add Department", 20, 0, 160, 40);
        addDepartmentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addDepartment();
            }
        });
        buttonPanel.add(addDepartmentButton);
        
        departmentCalculateDiscountPriceButton = createStyledButton("Calculate Discount", 200, 0, 160, 40);
        departmentCalculateDiscountPriceButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculateDiscountPrice();
            }
        });
        buttonPanel.add(departmentCalculateDiscountPriceButton);
        
        RemoveProductButton = createStyledButton("Remove Product", 380, 0, 160, 40);
        RemoveProductButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removeDepartment();
            }
        });
        buttonPanel.add(RemoveProductButton);
        
        DisplayButton = createStyledButton("Display", 560, 0, 160, 40);
        DisplayButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                displayDepartmentDetails();
            }
        });
        buttonPanel.add(DisplayButton);
        
        departmentFrame.add(buttonPanel);
        
        // Bottom button panel
        JPanel bottomPanel = new JPanel(null);
        bottomPanel.setBounds(30, 730, 800, 50);
        bottomPanel.setBackground(new Color(230, 240, 250));
        
        Clearbutton = createStyledButton("Clear", 200, 0, 160, 40);
        Clearbutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearDepartmentFields();
            }
        });
        bottomPanel.add(Clearbutton);
        
        departmentAddBackButton = createStyledButton("Back", 380, 0, 160, 40);
        departmentAddBackButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                departmentFrame.dispose();
                popUp();
            }
        });
        bottomPanel.add(departmentAddBackButton);
        
        departmentFrame.add(bottomPanel);
        
        departmentFrame.setLocationRelativeTo(frame);
        departmentFrame.setVisible(true);
    }
    
    private void retailerFrame() {
        retailerFrame = new JFrame("Retailer Store Management");
        retailerFrame.setSize(950, 850);
        retailerFrame.setFont(new Font("Arial", Font.BOLD, 18));
        retailerFrame.setLayout(null);
        retailerFrame.getContentPane().setBackground(new Color(255, 240, 245));
        
        // Title label
        JLabel titleLabel = new JLabel("Retailer Store Information");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setBounds(320, 15, 300, 30);
        retailerFrame.add(titleLabel);
        
        // Create input panel with background color
        JPanel inputPanel = new JPanel(null);
        inputPanel.setBounds(30, 60, 800, 600);
        inputPanel.setBackground(new Color(255, 230, 240));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Enter Retailer Details"));
        
        // Components for the retailer frame
        retailerStoreIdLabel = new JLabel("Store ID: ");
        retailerStoreIdLabel.setBounds(30, 30, 140, 35);
        retailerStoreIdLabel.setFont(new Font("Arial", Font.BOLD, 14));
        retailerStoreIdTextField = new JTextField();
        retailerStoreIdTextField.setBounds(200, 30, 180, 35);
        retailerStoreIdTextField.setFont(new Font("Arial", Font.PLAIN, 14));
        inputPanel.add(retailerStoreIdLabel);
        inputPanel.add(retailerStoreIdTextField);
        
        retailerStoreNameLabel = new JLabel("Store Name: ");
        retailerStoreNameLabel.setBounds(30, 70, 140, 35);
        retailerStoreNameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        retailerStoreNameTextField = new JTextField();
        retailerStoreNameTextField.setBounds(200, 70, 180, 35);
        retailerStoreNameTextField.setFont(new Font("Arial", Font.PLAIN, 14));
        inputPanel.add(retailerStoreNameLabel);
        inputPanel.add(retailerStoreNameTextField);
        
        retailerLocationLabel = new JLabel("Location: ");
        retailerLocationLabel.setBounds(30, 110, 140, 35);
        retailerLocationLabel.setFont(new Font("Arial", Font.BOLD, 14));
        retailerLocationTextField = new JTextField();
        retailerLocationTextField.setBounds(200, 110, 180, 35);
        retailerLocationTextField.setFont(new Font("Arial", Font.PLAIN, 14));
        inputPanel.add(retailerLocationLabel);
        inputPanel.add(retailerLocationTextField);
        
        retailerOpeningHourLabel = new JLabel("Opening Hour: ");
        retailerOpeningHourLabel.setBounds(30, 150, 140, 35);
        retailerOpeningHourLabel.setFont(new Font("Arial", Font.BOLD, 14));
        retailerOpeningHourTextField = new JTextField();
        retailerOpeningHourTextField.setBounds(200, 150, 180, 35);
        retailerOpeningHourTextField.setFont(new Font("Arial", Font.PLAIN, 14));
        inputPanel.add(retailerOpeningHourLabel);
        inputPanel.add(retailerOpeningHourTextField);
        
        retailerTotalSalesLabel = new JLabel("Total Sales: ");
        retailerTotalSalesLabel.setBounds(30, 190, 140, 35);
        retailerTotalSalesLabel.setFont(new Font("Arial", Font.BOLD, 14));
        retailerTotalSalesTextField = new JTextField();
        retailerTotalSalesTextField.setBounds(200, 190, 180, 35);
        retailerTotalSalesTextField.setFont(new Font("Arial", Font.PLAIN, 14));
        inputPanel.add(retailerTotalSalesLabel);
        inputPanel.add(retailerTotalSalesTextField);
        
        retailerTotalDiscountLabel = new JLabel("Total Discount: ");
        retailerTotalDiscountLabel.setBounds(30, 230, 140, 35);
        retailerTotalDiscountLabel.setFont(new Font("Arial", Font.BOLD, 14));
        retailerTotalDiscountTextField = new JTextField();
        retailerTotalDiscountTextField.setBounds(200, 230, 180, 35);
        retailerTotalDiscountTextField.setFont(new Font("Arial", Font.PLAIN, 14));
        inputPanel.add(retailerTotalDiscountLabel);
        inputPanel.add(retailerTotalDiscountTextField);
        
        retailerVatInclusivePriceLabel = new JLabel("VAT Inclusive Price: ");
        retailerVatInclusivePriceLabel.setBounds(30, 270, 140, 35);
        retailerVatInclusivePriceLabel.setFont(new Font("Arial", Font.BOLD, 14));
        retailerVatInclusivePriceTextField = new JTextField();
        retailerVatInclusivePriceTextField.setBounds(200, 270, 180, 35);
        retailerVatInclusivePriceTextField.setFont(new Font("Arial", Font.PLAIN, 14));
        inputPanel.add(retailerVatInclusivePriceLabel);
        inputPanel.add(retailerVatInclusivePriceTextField);
        
        retailerLoyaltyPointLabel = new JLabel("Loyalty Point: ");
        retailerLoyaltyPointLabel.setBounds(30, 310, 140, 35);
        retailerLoyaltyPointLabel.setFont(new Font("Arial", Font.BOLD, 14));
        retailerLoyaltyPointTextField = new JTextField();
        retailerLoyaltyPointTextField.setBounds(200, 310, 180, 35);
        retailerLoyaltyPointTextField.setFont(new Font("Arial", Font.PLAIN, 14));
        retailerLoyaltyPointTextField.setEditable(false);
        inputPanel.add(retailerLoyaltyPointLabel);
        inputPanel.add(retailerLoyaltyPointTextField);
        
        retailerIsPaymentOnlineBox = new JCheckBox("Is Payment Online");
        retailerIsPaymentOnlineBox.setBounds(30, 360, 220, 25);
        retailerIsPaymentOnlineBox.setFont(new Font("Arial", Font.BOLD, 14));
        inputPanel.add(retailerIsPaymentOnlineBox);
        
        JLabel purchasedYearLabel = new JLabel("Purchased Year: ");
        purchasedYearLabel.setBounds(30, 400, 140, 25);
        purchasedYearLabel.setFont(new Font("Arial", Font.BOLD, 14));
        inputPanel.add(purchasedYearLabel);
        
        retailerPurchasedYearBox = new JComboBox<>(new String[] {"2024", "2023", "2022", "2021", "2020"});
        retailerPurchasedYearBox.setBounds(200, 400, 100, 25);
        retailerPurchasedYearBox.setFont(new Font("Arial", Font.BOLD, 14));
        inputPanel.add(retailerPurchasedYearBox);
        
        retailerFrame.add(inputPanel);
        
        // Button panel
        JPanel buttonPanel = new JPanel(null);
        buttonPanel.setBounds(30, 670, 800, 50);
        buttonPanel.setBackground(new Color(255, 240, 245));
        
        addRetailerButton = createStyledButton("Add Retailer", 20, 0, 160, 40);
        addRetailerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addRetailer();
            }
        });
        buttonPanel.add(addRetailerButton);
        
        retailerLoyaltyPointButton = createStyledButton("Calculate Loyalty", 200, 0, 160, 40);
        retailerLoyaltyPointButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculateLoyaltyPoints();
            }
        });
        buttonPanel.add(retailerLoyaltyPointButton);
        
        RemoveProductButton = createStyledButton("Remove", 380, 0, 160, 40);
        RemoveProductButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removeRetailer();
            }
        });
        buttonPanel.add(RemoveProductButton);
        
        DisplayButton = createStyledButton("Display", 560, 0, 160, 40);
        DisplayButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                displayRetailerDetails();
            }
        });
        buttonPanel.add(DisplayButton);
        
        retailerFrame.add(buttonPanel);
        
        // Bottom button panel
        JPanel bottomPanel = new JPanel(null);
        bottomPanel.setBounds(30, 730, 800, 50);
        bottomPanel.setBackground(new Color(255, 240, 245));
        
        Clearbutton = createStyledButton("Clear", 200, 0, 160, 40);
        Clearbutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearRetailerFields();
            }
        });
        bottomPanel.add(Clearbutton);
        
        retailerAddBackButton = createStyledButton("Back", 380, 0, 160, 40);
        retailerAddBackButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                retailerFrame.dispose();
                popUp();
            }
        });
        bottomPanel.add(retailerAddBackButton);
        
        retailerFrame.add(bottomPanel);
        
        retailerFrame.setLocationRelativeTo(frame);
        retailerFrame.setVisible(true);
    
    }
    
    private void calculateDiscountPrice() {
        try {
            double markedPrice = Double.parseDouble(depratmentMarkedPriceTextField.getText());
            double sellingPrice = Double.parseDouble(depratmentSellingPriceTextField.getText());
            if (markedPrice < 0 || sellingPrice < 0) {
                throw new IllegalArgumentException("Prices must be non-negative.");
            }
            double discountAmount = markedPrice - sellingPrice;
            depratmentDiscountAmountTextField.setText(String.format("%.2f", discountAmount));
            
            // Update total discount
            double currentTotalDiscount = Double.parseDouble(depratmentTotalDiscountTextField.getText());
            depratmentTotalDiscountTextField.setText(String.format("%.2f", currentTotalDiscount + discountAmount));
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(departmentFrame, "Invalid input. Please enter valid numbers.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(departmentFrame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void calculateLoyaltyPoints() {
        try {
            double totalSales = Double.parseDouble(retailerTotalSalesTextField.getText());
            double totalDiscount = Double.parseDouble(retailerTotalDiscountTextField.getText());
            if (totalSales < 0 || totalDiscount < 0) {
                throw new IllegalArgumentException("Sales and discount amounts must be non-negative.");
            }
            double loyaltyPoints = (totalSales - totalDiscount) * 0.1; // Example calculation
            if (loyaltyPoints < 0){
                loyaltyPoints = 0;
            }
            retailerLoyaltyPointTextField.setText(String.format("%.2f", loyaltyPoints));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(retailerFrame, "Invalid input. Please enter valid numbers.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(retailerFrame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void displayDepartmentDetails() {
        String markedPrice = depratmentMarkedPriceTextField.getText();
        String sellingPrice = depratmentSellingPriceTextField.getText();
        String discountAmount = depratmentDiscountAmountTextField.getText();
        String storeId = depratmentStoreIdTextField.getText();
        String storeName = depratmentStoreNameTextField.getText();
        String productName = depratmentProductNameTextField.getText();
        String totalDiscount = depratmentTotalDiscountTextField.getText();
        String location = depratmentLocationTextField.getText();
        String openingHour = depratmentOpeningHourTextField.getText();
        String totalSales = depratmentTotalSalesTextField.getText();
        boolean isInSales = departmentIsInSalesBox.isSelected();

        JOptionPane.showMessageDialog(departmentFrame,
                "Store Id: " + storeId + "\n" +
                "Store Name: " + storeName + "\n" +
                "Location: " + location + "\n" +
                "Opening Hour: " + openingHour + "\n" +
                "Total Sales: " + totalSales + "\n" +
                "Total Discount: " + totalDiscount + "\n" +
                "Product Name: " + productName + "\n" +
                "Marked Price: " + markedPrice + "\n" +
                "Selling Price: " + sellingPrice + "\n" +
                "Discount Amount: " + discountAmount + "\n" +
                "Is In Sales: " + (isInSales ? "Yes" : "No"),
                "Department Details",
                JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void displayRetailerDetails() {
        String storeId = retailerStoreIdTextField.getText();
        String storeName = retailerStoreNameTextField.getText();
        String location = retailerLocationTextField.getText();
        String openingHour = retailerOpeningHourTextField.getText();
        String totalSales = retailerTotalSalesTextField.getText();
        String totalDiscount = retailerTotalDiscountTextField.getText();
        String vatInclusivePrice = retailerVatInclusivePriceTextField.getText();
        String loyaltyPoints = retailerLoyaltyPointTextField.getText();
        boolean isPaymentOnline = retailerIsPaymentOnlineBox.isSelected();
        String purchasedYear = (String) retailerPurchasedYearBox.getSelectedItem();

        JOptionPane.showMessageDialog(retailerFrame,
                "Store ID: " + storeId + "\n" +
                "Store Name: " + storeName + "\n" +
                "Location: " + location + "\n" +
                "Opening Hour: " + openingHour + "\n" +
                "Total Sales: " + totalSales + "\n" +
                "Total Discount: " + totalDiscount + "\n" +
                "VAT Inclusive Price: " + vatInclusivePrice + "\n" +
                "Loyalty Points: " + loyaltyPoints + "\n" +
                "Payment Online: " + (isPaymentOnline ? "Yes" : "No") + "\n" +
                "Purchased Year: " + purchasedYear,
                "Retailer Details",
                JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void addDepartment() {
        try {
            String markedPrice = depratmentMarkedPriceTextField.getText();
            String sellingPrice = depratmentSellingPriceTextField.getText();
            String discountAmount = depratmentDiscountAmountTextField.getText();
            String storeId = depratmentStoreIdTextField.getText();
            String storeName = depratmentStoreNameTextField.getText();
            String productName = depratmentProductNameTextField.getText();
            String totalDiscount = depratmentTotalDiscountTextField.getText();
            String location = depratmentLocationTextField.getText();
            String openingHour = depratmentOpeningHourTextField.getText();
            String totalSales = depratmentTotalSalesTextField.getText();
            boolean isInSales = departmentIsInSalesBox.isSelected();
            
            // Validate required fields
            if (storeId.isEmpty() || storeName.isEmpty() || productName.isEmpty()) {
                JOptionPane.showMessageDialog(departmentFrame, "Please fill in all required fields.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String departmentDetails = String.format("Store ID: %s, Store Name: %s, Product: %s, Marked Price: %s, Selling Price: %s, Discount Amount: %s, Is In Sales: %s",
            storeId, storeName, productName, markedPrice, sellingPrice, discountAmount, (isInSales ? "Yes" : "No"));
            departmentList.add(departmentDetails);
            
            // Create Department object and add to stores list
            int id = Integer.parseInt(storeId);
            double sales = totalSales.isEmpty() ? 0 : Double.parseDouble(totalSales);
            double discount = totalDiscount.isEmpty() ? 0 : Double.parseDouble(totalDiscount);
            double mPrice = markedPrice.isEmpty() ? 0 : Double.parseDouble(markedPrice);
            
            Department department = new Department(id, storeName, location, openingHour, sales, discount, productName, mPrice);
            stores.add(department);
            
            JOptionPane.showMessageDialog(departmentFrame, "Department added successfully!\n" + departmentDetails, "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(departmentFrame, "Invalid number format in one or more fields.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void removeDepartment() {
        if (departmentList.isEmpty()) {
            JOptionPane.showMessageDialog(departmentFrame, "No departments to remove.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String[] options = departmentList.toArray(new String[0]);
        String departmentToRemove = (String) JOptionPane.showInputDialog(
            departmentFrame,
            "Select department to remove:",
            "Remove Department",
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            options[0]
        );
        
        if (departmentToRemove != null) {
            int index = departmentList.indexOf(departmentToRemove);
            String removedDepartment = departmentList.remove(index);
            if (index < stores.size()) {
                stores.remove(index);
            }
            JOptionPane.showMessageDialog(departmentFrame, "Removed department: \n" + removedDepartment, "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void addRetailer() {
        try {
            String storeId = retailerStoreIdTextField.getText();
            String storeName = retailerStoreNameTextField.getText();
            String location = retailerLocationTextField.getText();
            String openingHour = retailerOpeningHourTextField.getText();
            String totalSales = retailerTotalSalesTextField.getText();
            String totalDiscount = retailerTotalDiscountTextField.getText();
            String vatInclusivePrice = retailerVatInclusivePriceTextField.getText();
            String loyaltyPoints = retailerLoyaltyPointTextField.getText();
            boolean isPaymentOnline = retailerIsPaymentOnlineBox.isSelected();
            String purchasedYear = (String) retailerPurchasedYearBox.getSelectedItem();

            // Validate required fields
            if (storeId.isEmpty() || storeName.isEmpty()) {
                JOptionPane.showMessageDialog(retailerFrame, "Please fill in all required fields.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String retailerDetails = String.format("Store ID: %s, Store Name: %s, Location: %s, Opening Hour: %s, Total Sales: %s, Total Discount: %s, VAT Inclusive Price: %s, Loyalty Points: %s, Payment Online: %s, Purchased Year: %s",
            storeId, storeName, location, openingHour, totalSales, totalDiscount, vatInclusivePrice, loyaltyPoints, (isPaymentOnline ? "Yes" : "No"), purchasedYear);
            retailerList.add(retailerDetails);
            
            // Create Retailer object and add to stores list
            int id = Integer.parseInt(storeId);
            double sales = totalSales.isEmpty() ? 0 : Double.parseDouble(totalSales);
            double discount = totalDiscount.isEmpty() ? 0 : Double.parseDouble(totalDiscount);
            int vatPrice = vatInclusivePrice.isEmpty() ? 0 : Integer.parseInt(vatInclusivePrice);
            
            Retailer retailer = new Retailer(id, storeName, location, openingHour, sales, discount, vatPrice, isPaymentOnline, purchasedYear);
            stores.add(retailer);
            
            JOptionPane.showMessageDialog(retailerFrame, "Retailer added successfully!\n" + retailerDetails, "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(retailerFrame, "Invalid number format in one or more fields.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void removeRetailer() {
        if (retailerList.isEmpty()) {
            JOptionPane.showMessageDialog(retailerFrame, "No retailers to remove.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String[] options = retailerList.toArray(new String[0]);
        String retailerToRemove = (String) JOptionPane.showInputDialog(
            retailerFrame,
            "Select retailer to remove:",
            "Remove Retailer",
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            options[0]
        );
        
        if (retailerToRemove != null) {
            int index = retailerList.indexOf(retailerToRemove);
            String removedRetailer = retailerList.remove(index);
            if (index < stores.size()) {
                stores.remove(index);
            }
            JOptionPane.showMessageDialog(retailerFrame, "Removed retailer: \n" + removedRetailer, "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void clearDepartmentFields() {
        depratmentStoreIdTextField.setText("");
        depratmentStoreNameTextField.setText("");
        depratmentLocationTextField.setText("");
        depratmentOpeningHourTextField.setText("");
        depratmentTotalSalesTextField.setText("");
        depratmentTotalDiscountTextField.setText("");
        depratmentProductNameTextField.setText("");
        depratmentMarkedPriceTextField.setText("");
        depratmentSellingPriceTextField.setText("");
        depratmentDiscountAmountTextField.setText("");
        departmentIsInSalesBox.setSelected(false);
    }
    
    private void clearRetailerFields() {
        retailerStoreIdTextField.setText("");
        retailerStoreNameTextField.setText("");
        retailerLocationTextField.setText("");
        retailerOpeningHourTextField.setText("");
        retailerTotalSalesTextField.setText("");
        retailerTotalDiscountTextField.setText("");
        retailerVatInclusivePriceTextField.setText("");
        retailerLoyaltyPointTextField.setText("");
        retailerIsPaymentOnlineBox.setSelected(false);
        retailerPurchasedYearBox.setSelectedIndex(0);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new StoreGUI();
            }
        });
    }
}
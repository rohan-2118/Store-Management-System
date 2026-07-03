class Department extends Store {
    // Additional attributes
    private String productName;
    private double markedPrice;
    private double sellingPrice;
    private boolean isInSales;
    
    // Constructor
    public Department(int storeId, String storeName, String storeLocation, String openingHour, 
                     double totalSales, double totalDiscount, String productName, double markedPrice) {
        super(storeId, storeName, storeLocation, openingHour);
        super.setTotalSales(totalSales);
        super.setTotalDiscount(totalDiscount);
        this.productName = productName;
        this.markedPrice = markedPrice;
        this.isInSales = true;
        this.sellingPrice = 0;
    }
 
    // Accessor methods
    public String getProductName() {
        return productName;
    }
 
    public double getMarkedPrice() {
        return markedPrice;
    }
 
    public double getSellingPrice() {
        return sellingPrice;
    }
 
    public boolean isInSales() {
        return isInSales;
    }
 
    // Mutator method for marked price
    public void setMarkedPrice(double markedPrice) {
        this.markedPrice = markedPrice;
    }
 
    // Method to calculate selling price
    public void calculateDiscount(boolean isInSales, double markedPrice) {
        double discountPercent;
        if (markedPrice >= 5000) {
            discountPercent = 0.20;
        } else if (markedPrice >= 3000) {
            discountPercent = 0.10;
        } else if (markedPrice >= 1000) {
            discountPercent = 0.05;
        } else {
            discountPercent = 0;
        }
        this.sellingPrice = markedPrice - (markedPrice * discountPercent);
        setTotalDiscount(markedPrice * discountPercent);
        setTotalSales(sellingPrice);
        this.isInSales = false;
    }
    
    // Display method
    @Override
    public void displayDetails() {
        super.displayDetails();
        if (isInSales) {
            System.out.println("Product Name: " + productName);
            System.out.println("Marked Price: " + markedPrice);
        } else {
            System.out.println("Product Name: " + productName);
            System.out.println("Selling Price: " + sellingPrice);
        }
    }
}

class Retailer extends Store {
    // Additional attributes
    private int vatInclusivePrice;
    private double loyaltyPoint;
    private boolean isPaymentOnline;
    private String purchasedYear;
    private boolean removed;
    
    // Constructor
    public Retailer(int storeId, String storeName, String storeLocation, String openingHour, 
                   double totalSales, double totalDiscount, int vatInclusivePrice,
                   boolean isPaymentOnline, String purchasedYear) {
        super(storeId, storeName, storeLocation, openingHour);
        super.setTotalSales(totalSales);
        super.setTotalDiscount(totalDiscount);
        this.vatInclusivePrice = vatInclusivePrice;
        this.isPaymentOnline = isPaymentOnline;
        this.purchasedYear = purchasedYear;
        this.loyaltyPoint = 0;
        this.removed = false;
    }
                  
    // Accessor methods                 
    public int getVatInclusivePrice() {
        return vatInclusivePrice;
    }
 
    public double getLoyaltyPoint() {
        return loyaltyPoint;
    }
 
    public boolean isPaymentOnline() {
        return isPaymentOnline;
    }
 
    public String getPurchasedYear() {
        return purchasedYear;
    }
 
    // Mutator method for isPaymentOnline
    public void setPaymentOnline(boolean isPaymentOnline) {
        this.isPaymentOnline = isPaymentOnline;
    }
 
    // Method to set loyalty point based on VAT payments
    public void setLoyaltyPoint() {
        if (isPaymentOnline) {
            this.loyaltyPoint = (vatInclusivePrice * 0.01);
        }
    }
 
    // Method to remove product
    public void removeProduct() {
        if (loyaltyPoint == 0 && ("2020".equals(purchasedYear) || "2022".equals(purchasedYear))) {
            this.vatInclusivePrice = 0;
            this.loyaltyPoint = 0;
            this.isPaymentOnline = false;
            this.removed = true;
        }
    }
 
    // Display method
    @Override
    public void displayDetails() {
        if (!removed) {
            super.displayDetails();
            System.out.println("VAT Inclusive Price: " + vatInclusivePrice);
            System.out.println("Loyalty Point: " + loyaltyPoint);
            System.out.println("Purchased Year: " + purchasedYear);
        } else {
            super.displayDetails();
            System.out.println("Product has been removed");
        }
    }
}
class Store {
    // Attributes
    private int storeId;
    private String storeName;
    private String storeLocation;
    private String openingHour;
    private double totalSales;
    private double totalDiscount;

    // Constructor   
    public Store(int storeId, String storeName, String storeLocation, String openingHour) {
        this.storeId = storeId;
        this.storeName = storeName;
        this.storeLocation = storeLocation;
        this.openingHour = openingHour;
        this.totalSales = 0.0d;
        this.totalDiscount = 0.0d;
    } 

    // Accessor methods
    public int getStoreId() {
        return this.storeId;
    }

    public String getStoreName() {
        return this.storeName;
    }

    public String getStoreLocation() {
        return this.storeLocation;
    }

    public String getOpeningHour() {
        return this.openingHour;
    }

    public double getTotalSales() {
        return this.totalSales;
    }

    public double getTotalDiscount() {
        return this.totalDiscount;
    }

    // Mutator method for total sales
    public void setTotalSales(double totalSales) {
        this.totalSales = totalSales;
    }

    // Mutator method for total discount
    public void setTotalDiscount(double totalDiscount) {
        this.totalDiscount = totalDiscount;
    }

    // Display method
    public void displayDetails() {
        System.out.println("Store ID: " + getStoreId());
        System.out.println("Store Name: " + getStoreName());
        System.out.println("Store Location: " + getStoreLocation());
        System.out.println("Opening Hour: " + getOpeningHour());
        if (this.totalSales == 0 && this.totalDiscount == 0) {
            System.out.println("Total sales and total discount have not been executed");
        } else {
            System.out.println("The total sales is " + getTotalSales());
            System.out.println("The total discount is " + getTotalDiscount());
        }
    }
}
public class Product {
    private String productCode;
    private String productDesc;
    private int size; // size of the tile or item in cm where applicable
    private Integer productPrice; // price of the product in GBP
    private int stockLevel; // inventory in individual units
    private boolean hasAnETA; // is this product on order from our suppliers
    private int incomingDeliveryEta;  // in days
    private int outstandingOrderQuantity; // if the product is on any customer orders, this should add up the totals of all the orders for this product

    public Product(String productCode, String productDesc, int size, Integer productPrice, int stockLevel, boolean hasAnETA, int outstandingOrderQuantity) {
        this.productCode = productCode;
        this.productDesc = productDesc;
        this.size = size;
        this.productPrice = productPrice;
        this.stockLevel = stockLevel;
        this.setHasAnETA(false);
        this.outstandingOrderQuantity = outstandingOrderQuantity;
    }

        public String getProductCode() {
            return this.productCode;
    }

    public String getProductDesc() {
        return this.productDesc;
    }

    public int getSize() {
        return this.size;
    }

    public void setProductPrice(Integer productPrice) {
        this.productPrice = productPrice;
    }
    public Integer getProductPrice() {
        return this.productPrice;
    }

    public int getStockLevel() {
        return this.stockLevel;
    }

   public boolean hasAnETA() {
        return this.hasAnETA;
    }
    public void setHasAnETA(boolean hasAnETA) {
        this.hasAnETA = hasAnETA;
    }

    public int getIncomingDeliveryEta() {
        return this.incomingDeliveryEta;
    }

    public int getOutstandingOrderQuantity() {
        return this.outstandingOrderQuantity;
    }
}

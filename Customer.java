public class Customer {
    private String  custId;
    private String custForename;
    private String custSurname;
    private boolean custHasActiveOrder; // does this customer have an active order in the system


    public Customer(String custId, String custForename, String custSurname, boolean custHasActiveOrder) {
        this.custId = custId;
        this.custForename = custForename;
        this.custSurname = custSurname;
        this.custHasActiveOrder = custHasActiveOrder;
    }

    public String getPreviousOrder() {
        // Implementation for retrieving previous order
        return null;
    }

    public String getCustomerOrders() {
        // Implementation for retrieving customer orders
        return null;
    }

    public String getCustName() {
        return this.custForename + " " + this.custSurname;
    }   

    public String getCustId() {
        return this.custId;
    }

    public boolean hasActiveOrder() {
        return this.custHasActiveOrder;
    }


}


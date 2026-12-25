public class Order {
    private String salesOrderNo; // sales order number
    private String productsOnOrder; // takes products we've made in the product class and puts them into this sales order 
    private int productQuantities; // how many of each product is on this order
    private Customer customer; // the customer who placed this order

    public Order(String salesOrderNo, String productsOnOrder, int productQuantities, Customer customer) {
        this.salesOrderNo = salesOrderNo;
        this.productsOnOrder = productsOnOrder;
        this.productQuantities = productQuantities;
        this.customer = customer;
    }

    public String getSalesOrderNo() {
        return this.salesOrderNo;
    }
    public String getProductsOnOrder() {
        return this.productsOnOrder;
    }
    public int getProductQuantities() {
        return this.productQuantities;
    }

    public Customer getCustomer() {
        return this.customer;
    }
}

package task4;

public class ProductStats {
    private String productName;
    private long orderCount;

    public ProductStats(String productName, long orderCount) {
        this.productName = productName;
        this.orderCount = orderCount;
    }

    public long getOrderCount() { return orderCount; }

    @Override
    public String toString() {
        return "ProductStats(\"" + productName + "\", " + orderCount + ")";
    }
}
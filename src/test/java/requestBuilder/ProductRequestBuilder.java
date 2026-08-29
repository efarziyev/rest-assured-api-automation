package requestBuilder;

public class ProductRequestBuilder {

    private String name;
    private double amount;
    private String productDateTime;
    private String productType;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getProductDateTime() {
        return productDateTime;
    }

    public void setProductDateTime(String productDateTime) {
        this.productDateTime = productDateTime;
    }

    public String getProductType() {
        return productType;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }
}

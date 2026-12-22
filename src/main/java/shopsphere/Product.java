package main.java.shopsphere;

import java.math.BigDecimal;
import java.util.Objects;

public class Product {
    private String productId;
    private String productName;
    private String category = "";
    private BigDecimal unitPrice;
    private int availableQuantity;

    public Product(String productId, String productName, BigDecimal unitPrice, int availableQuantity) {
        this.productId = Objects.requireNonNull(productId);
        this.productName = Objects.requireNonNull(productName);
        this.category = Objects.requireNonNull(category);
        this.unitPrice = Objects.requireNonNull(unitPrice);
        if (unitPrice.signum() < 0 || availableQuantity < 0) {
            throw new IllegalArgumentException("Invalid product values");
        }
        this.availableQuantity = availableQuantity;
    }

    public String getProductId() {
        return productId;
    }
    public String getProductName() {
        return productName;
    }
    public BigDecimal getUnitPrice() {
        return unitPrice;
    }
    public int getAvailableQuantity() {
        return availableQuantity;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setPrice(BigDecimal price) {
        this.unitPrice = price;
    }

    public void setAvailableQuantity(int availableQuantity) {
        this.availableQuantity = availableQuantity;
    }

    public String getCategory() {
        return category;
    }
}

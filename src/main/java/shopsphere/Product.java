package shopsphere;

import java.math.BigDecimal;
import java.util.Objects;

public final class Product {

    private final String productId;
    private final String productName;
    private final String category;
    private final BigDecimal unitPrice;
    private final int availableQuantity;

    public Product(String productId, String productName,
                   String category, BigDecimal unitPrice,
                   int availableQuantity) {

        this.productId = Objects.requireNonNull(productId);
        this.productName = Objects.requireNonNull(productName);
        this.category = Objects.requireNonNull(category);
        this.unitPrice = Objects.requireNonNull(unitPrice);

        if (productId.isBlank() || productName.isBlank()
                || category.isBlank()) {
            throw new IllegalArgumentException(
                    "Product fields cannot be blank");
        }

        if (unitPrice.signum() < 0 || availableQuantity < 0) {
            throw new IllegalArgumentException(
                    "Invalid product values");
        }

        this.availableQuantity = availableQuantity;
    }

    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public String getCategory() {
        return category;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }
}
package main.java.shopsphere;

import java.util.List;
import java.util.Locale;
import java.util.Objects;

public class ProductSearch {
        public List<Product> search(List<Product> products,String query) {

        if (products == null || query == null || query.isBlank()) {
            return List.of();
        }

        String q = query.strip().toLowerCase(Locale.ROOT);

        return products.stream()
                .filter(Objects::nonNull)
                .filter(p ->
                        p.getProductName().toLowerCase(Locale.ROOT).contains(q)
                        || p.getProductId().toLowerCase(Locale.ROOT).contains(q)
                        || p.getCategory().toLowerCase(Locale.ROOT).contains(q))
                .toList();
    }
}

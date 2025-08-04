package ru.bi.kovaleva.task04;

import java.util.Map;
import java.util.HashMap;
import java.util.List;

public class BasketImpl implements Basket {

    private final Map<String, Integer> products = new HashMap<>();

    @Override
    public void addProduct(String product, int quantity) {
        if (product == null || quantity <= 0) {
            return;
        }

        products.merge(product, quantity, Integer::sum);
    }

    @Override
    public void removeProduct(String product) {
        if (product == null) {
            return;
        }
        products.remove(product);
    }

    @Override
    public void updateProductQuantity(String product, int quantity) {
        if (product == null) {
            return;
        }

        if (quantity <= 0) {
            products.remove(product);
        } else {
            products.put(product, quantity);
        }
    }

    @Override
    public void clear() {
        products.clear();
    }

    @Override
    public List<String> getProducts() {
        return List.copyOf(products.keySet());
    }

    @Override
    public int getProductQuantity(String product) {
        if (product == null) {
            return 0;
        }

        return products.getOrDefault(product, 0);
    }
}

package com.rahma.stock_management.data;

import com.rahma.stock_management.model.Category;
import com.rahma.stock_management.model.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductData {

    private static ProductData instance;
    private final List<Product> productList;

    private ProductData() {
        productList = new ArrayList<>();

        productList.add(new Product(
                1L,
                "Laptop",
                "Gaming laptop",
                10,
                10,
                CategoryData.getInstance().getCategories().get(0)
        ));

        productList.add(new Product(
                2L,
                "Smartphone",
                "Android phone",
                20,
                15,
                CategoryData.getInstance().getCategories().get(0)
        ));
    }

    public static ProductData getInstance() {
        if (instance == null) {
            instance = new ProductData();
        }
        return instance;
    }

    public List<Product> getProductList() {
        return productList;
    }

    public void addProduct(Product product) {
        productList.add(product);
    }

    public void updateProduct(int index, Product product) {
        if (index >= 0 && index < productList.size()) {
            productList.set(index, product);
        }
    }

    public void removeProduct(int index) {
        if (index >= 0 && index < productList.size()) {
            productList.remove(index);
        }
    }
}

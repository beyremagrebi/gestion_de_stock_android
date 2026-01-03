package com.rahma.stock_management.model;

import androidx.annotation.NonNull;



public class Product{

    private Long id;
    private String name;
    private String description;
    private int minStock;
    private int currentStock;
    private Category category;

    public Product() {}

    public Product(Long id, String name, String description, int minStock,
                   int currentStock, Category category) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.minStock = minStock;
        this.currentStock = currentStock;
        this.category = category;
    }

    // ===== Getters =====
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getMinStock() {
        return minStock;
    }

    public int getCurrentStock() {
        return currentStock;
    }

    public Category getCategory() {
        return category;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }





    public void setCategory(Category category) {
        this.category = category;
    }

    @NonNull
    @Override
    public String toString() {
        return name;
    }
}

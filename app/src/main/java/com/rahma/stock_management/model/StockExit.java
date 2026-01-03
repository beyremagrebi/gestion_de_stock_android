package com.rahma.stock_management.model;

import java.util.Date;

public class StockExit {

    private long id;
    private Date date;
    private int quantity;
    private Product product;
    private User user;

    public StockExit() {}



    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}

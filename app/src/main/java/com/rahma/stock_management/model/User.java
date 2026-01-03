package com.rahma.stock_management.model;

import androidx.annotation.NonNull;

public class User {
    private final long id;
    private String name;
    private final String email;
    private final int imageResId; // resource ID for user image

    public User(long id, String name, String email, int imageResId) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.imageResId = imageResId;
    }

    public long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public int getImageResId() { return imageResId; } // <--- add this

    public void setName(String name) { this.name = name; }


    @NonNull
    @Override
    public String toString() {
        return name;
    }
}

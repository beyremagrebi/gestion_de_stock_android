package com.rahma.stock_management.data;

import com.rahma.stock_management.model.Category;
import java.util.ArrayList;
import java.util.List;

public class CategoryData {

    private static CategoryData instance;
    private final List<Category> categoryList;

    private CategoryData() {
        categoryList = new ArrayList<>();


        categoryList.add(new Category(1L, "Electronics", "Electronic devices"));
        categoryList.add(new Category(2L, "Accessories", "Accessories & tools"));
    }

    public static CategoryData getInstance() {
        if (instance == null) {
            instance = new CategoryData();
        }
        return instance;
    }

    public List<Category> getCategories() {
        return categoryList;
    }

    public void addCategory(Category category) {
        categoryList.add(category);
    }

    public void updateCategory(int position, Category category) {
        if (position >= 0 && position < categoryList.size()) {
            categoryList.set(position, category);
        }
    }


}

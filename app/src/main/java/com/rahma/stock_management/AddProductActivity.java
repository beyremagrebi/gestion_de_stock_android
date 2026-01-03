package com.rahma.stock_management;


import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import com.google.android.material.textfield.TextInputEditText;
import com.rahma.stock_management.data.CategoryData;
import com.rahma.stock_management.data.ProductData;
import com.rahma.stock_management.model.Category;
import com.rahma.stock_management.model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class AddProductActivity extends AppCompatActivity {

    private TextInputEditText etName, etStock;
    private MaterialAutoCompleteTextView spCategory;

    private List<Category> categoryList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_product);

        etName = findViewById(R.id.aetName);
        etStock = findViewById(R.id.aetStock);
        spCategory = findViewById(R.id.aetCategory);
        MaterialButton btnSave = findViewById(R.id.addBtnSave);


        categoryList = CategoryData.getInstance().getCategories();
        List<String> categoryNames = new ArrayList<>();
        for (Category c : categoryList) categoryNames.add(c.getName());


        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_dropdown_item_1line,
                categoryNames
        );
        spCategory.setAdapter(adapter);

        btnSave.setOnClickListener(v -> addProduct());
    }

    private void addProduct() {
        String name = Objects.requireNonNull(etName.getText()).toString().trim();
        String categoryName = spCategory.getText().toString().trim();
        String stockStr = Objects.requireNonNull(etStock.getText()).toString().trim();

        if (name.isEmpty() || categoryName.isEmpty() || stockStr.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        int stock;
        try {
            stock = Integer.parseInt(stockStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Stock must be a number", Toast.LENGTH_SHORT).show();
            return;
        }


        Category selectedCategory = null;
        for (Category c : categoryList) {
            if (c.getName().equals(categoryName)) {
                selectedCategory = c;
                break;
            }
        }

        if (selectedCategory == null) {
            Toast.makeText(this, "Please select a valid category", Toast.LENGTH_SHORT).show();
            return;
        }


        long newId = ProductData.getInstance().getProductList().size() + 1L;

        Product newProduct = new Product(
                newId,
                name,
                "",
                0,
                stock,
                selectedCategory
        );


        ProductData.getInstance().addProduct(newProduct);

        Toast.makeText(this, "Product added", Toast.LENGTH_SHORT).show();


        setResult(RESULT_OK);
        finish();
    }
}

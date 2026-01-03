package com.rahma.stock_management;

import android.content.Intent;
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

public class EditProductActivity extends AppCompatActivity {

    private TextInputEditText etName, etStock;
    private MaterialAutoCompleteTextView spCategory;
    private int productPosition;

    private List<Category> categoryList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_product);

        etName = findViewById(R.id.etName);
        etStock = findViewById(R.id.etStock);
        spCategory = findViewById(R.id.spCategory);
        MaterialButton btnSave = findViewById(R.id.btnSave);

        // Load all categories
        categoryList = CategoryData.getInstance().getCategories();
        List<String> categoryNames = new ArrayList<>();
        for (Category c : categoryList) categoryNames.add(c.getName());

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_dropdown_item_1line,
                categoryNames
        );
        spCategory.setAdapter(adapter);

        // Get passed product data
        Intent intent = getIntent();
        if (intent != null) {
            productPosition = intent.getIntExtra("position", -1);
            String productName = intent.getStringExtra("productName");
            String productCategory = intent.getStringExtra("productCategory");
            int productStock = intent.getIntExtra("productStock", 0);

            etName.setText(productName);
            etStock.setText(String.valueOf(productStock));
            spCategory.setText(productCategory, false); // set dropdown selection
        }

        btnSave.setOnClickListener(v -> saveChanges());
    }

    private void saveChanges() {
        String newName = Objects.requireNonNull(etName.getText()).toString().trim();
        String newCategoryName = spCategory.getText().toString().trim();
        String stockStr = Objects.requireNonNull(etStock.getText()).toString().trim();

        if (newName.isEmpty() || newCategoryName.isEmpty() || stockStr.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        int newStock;
        try {
            newStock = Integer.parseInt(stockStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Stock must be a number", Toast.LENGTH_SHORT).show();
            return;
        }


        Category selectedCategory = null;
        for (Category c : categoryList) {
            if (c.getName().equals(newCategoryName)) {
                selectedCategory = c;
                break;
            }
        }

        if (selectedCategory == null) {
            Toast.makeText(this, "Invalid category selected", Toast.LENGTH_SHORT).show();
            return;
        }


        Product oldProduct = ProductData.getInstance().getProductList().get(productPosition);


        Product updatedProduct = new Product(
                oldProduct.getId(),
                newName,
                oldProduct.getDescription(),
                oldProduct.getMinStock(),
                newStock,
                selectedCategory
        );


        ProductData.getInstance().updateProduct(productPosition, updatedProduct);

        Toast.makeText(this, "Product updated", Toast.LENGTH_SHORT).show();


        Intent data = new Intent();
        data.putExtra("position", productPosition);
        setResult(RESULT_OK, data);
        finish();
    }
}

package com.rahma.stock_management;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.rahma.stock_management.data.CategoryData;
import com.rahma.stock_management.model.Category;

import java.util.Objects;

public class AddCategoryActivity extends AppCompatActivity {

    private TextInputEditText etCategoryName, etCategoryDescription;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_category);

        etCategoryName = findViewById(R.id.etCategoryName);
        etCategoryDescription = findViewById(R.id.etCategoryDescription);
        MaterialButton btnSave = findViewById(R.id.btnSaveCategory);

        btnSave.setOnClickListener(v -> saveCategory());
    }

    private void saveCategory() {
        String name = Objects.requireNonNull(etCategoryName.getText()).toString().trim();
        String desc = Objects.requireNonNull(etCategoryDescription.getText()).toString().trim();

        if (name.isEmpty() || desc.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }


        long newId = CategoryData.getInstance().getCategories().size() + 1L;

        Category newCategory = new Category(newId, name, desc);
        CategoryData.getInstance().addCategory(newCategory);

        Toast.makeText(this, "Category added", Toast.LENGTH_SHORT).show();

        setResult(RESULT_OK);
        finish();
    }
}

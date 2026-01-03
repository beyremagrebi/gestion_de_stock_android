package com.rahma.stock_management;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.rahma.stock_management.data.CategoryData;
import com.rahma.stock_management.model.Category;

import java.util.Objects;

public class EditCategoryActivity extends AppCompatActivity {

    private TextInputEditText etName, etDescription;
    private int categoryPosition;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_category);

        etName = findViewById(R.id.eetCategoryName);
        etDescription = findViewById(R.id.eetCategoryDescription);
        MaterialButton btnSave = findViewById(R.id.ebtnSaveCategory);


        Intent intent = getIntent();
        if (intent != null) {
            categoryPosition = intent.getIntExtra("position", -1);
            String name = intent.getStringExtra("categoryName");
            String description = intent.getStringExtra("categoryDescription");

            etName.setText(name);
            etDescription.setText(description);
        }

        btnSave.setOnClickListener(v -> saveCategory());
    }

    private void saveCategory() {
        String name = Objects.requireNonNull(etName.getText()).toString().trim();
        String description = Objects.requireNonNull(etDescription.getText()).toString().trim();

        if (name.isEmpty() || description.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }


        Category oldCategory = CategoryData.getInstance().getCategories().get(categoryPosition);

        Category updatedCategory = new Category(
                oldCategory.getId(),
                name,
                description
        );


        CategoryData.getInstance().updateCategory(categoryPosition, updatedCategory);

        Toast.makeText(this, "Category updated", Toast.LENGTH_SHORT).show();


        Intent data = new Intent();
        data.putExtra("position", categoryPosition);
        setResult(RESULT_OK, data);
        finish();
    }
}

package com.rahma.stock_management;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import com.rahma.stock_management.data.StockEntryData;
import com.rahma.stock_management.data.ProductData;
import com.rahma.stock_management.data.UserData;
import com.rahma.stock_management.model.Product;
import com.rahma.stock_management.model.StockEntry;
import com.rahma.stock_management.model.User;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class EditStockEntryActivity extends AppCompatActivity {

    private MaterialAutoCompleteTextView spinnerProduct, spinnerUser;
    private EditText etQuantity, etDate;

    private int position;
    private StockEntry entry;

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_stock_entry);

        spinnerProduct = findViewById(R.id.spinnerProduct);
        spinnerUser = findViewById(R.id.spinnerUser);
        etQuantity = findViewById(R.id.etQuantity);
        etDate = findViewById(R.id.etDate);
        Button btnSave = findViewById(R.id.btnSaveStockEntry);

        // Get position from intent
        position = getIntent().getIntExtra("position", -1);
        if (position == -1) {
            Toast.makeText(this, "Invalid stock entry", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        entry = StockEntryData.getInstance().getStockEntries().get(position);


        List<Product> products = ProductData.getInstance().getProductList();
        ArrayAdapter<Product> productAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, products);
        spinnerProduct.setAdapter(productAdapter);
        spinnerProduct.setText(entry.getProduct().getName(), false); // show current product


        List<User> users = UserData.getInstance().getUsers();
        ArrayAdapter<User> userAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, users);
        spinnerUser.setAdapter(userAdapter);
        spinnerUser.setText(entry.getUser().getName(), false); // show current user


        etQuantity.setText(String.valueOf(entry.getQuantity()));


        Calendar cal = Calendar.getInstance();
        cal.setTime(entry.getDate());
        etDate.setText(cal.get(Calendar.YEAR) + "-" + (cal.get(Calendar.MONTH) + 1) + "-" + cal.get(Calendar.DAY_OF_MONTH));

        etDate.setOnClickListener(v -> showDatePicker());

        btnSave.setOnClickListener(v -> saveEntry());
    }

    @SuppressLint("SetTextI18n")
    private void showDatePicker() {
        final Calendar calendar = Calendar.getInstance();
        try {
            String[] parts = etDate.getText().toString().split("-");
            calendar.set(Calendar.YEAR, Integer.parseInt(parts[0]));
            calendar.set(Calendar.MONTH, Integer.parseInt(parts[1]) - 1);
            calendar.set(Calendar.DAY_OF_MONTH, Integer.parseInt(parts[2]));
        } catch (Exception ignored) {}

        new DatePickerDialog(this,
                (view, year, month, dayOfMonth) -> {
                    month += 1;
                    etDate.setText(year + "-" + month + "-" + dayOfMonth);
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        ).show();
    }

    private void saveEntry() {
        String productName = spinnerProduct.getText().toString().trim();
        String userName = spinnerUser.getText().toString().trim();
        String quantityStr = etQuantity.getText().toString().trim();
        String dateStr = etDate.getText().toString().trim();

        if (productName.isEmpty() || userName.isEmpty() || quantityStr.isEmpty() || dateStr.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        // Find selected Product
        Product selectedProduct = null;
        for (Product p : ProductData.getInstance().getProductList()) {
            if (p.getName().equals(productName)) {
                selectedProduct = p;
                break;
            }
        }

        // Find selected User
        User selectedUser = null;
        for (User u : UserData.getInstance().getUsers()) {
            if (u.getName().equals(userName)) {
                selectedUser = u;
                break;
            }
        }

        if (selectedProduct == null || selectedUser == null) {
            Toast.makeText(this, "Invalid product or user", Toast.LENGTH_SHORT).show();
            return;
        }

        int quantity;
        try {
            quantity = Integer.parseInt(quantityStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Quantity must be a number", Toast.LENGTH_SHORT).show();
            return;
        }

        // Parse date
        Date entryDate = new Date();
        try {
            String[] parts = dateStr.split("-");
            Calendar cal = Calendar.getInstance();
            cal.set(Calendar.YEAR, Integer.parseInt(parts[0]));
            cal.set(Calendar.MONTH, Integer.parseInt(parts[1]) - 1);
            cal.set(Calendar.DAY_OF_MONTH, Integer.parseInt(parts[2]));
            entryDate = cal.getTime();
        } catch (Exception ignored) {}

        // Update stock entry
        entry.setProduct(selectedProduct);
        entry.setUser(selectedUser);
        entry.setQuantity(quantity);
        entry.setDate(entryDate);

        StockEntryData.getInstance().updateStockEntry(position, entry);

        Toast.makeText(this, "Stock entry updated", Toast.LENGTH_SHORT).show();
        setResult(RESULT_OK);
        finish();
    }
}

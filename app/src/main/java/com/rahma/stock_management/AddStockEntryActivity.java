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

public class AddStockEntryActivity extends AppCompatActivity {

    private MaterialAutoCompleteTextView spinnerProduct, spinnerUser;
    private EditText etQuantity, etDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_stock_entry);

        spinnerProduct = findViewById(R.id.spinnerProduct);
        spinnerUser = findViewById(R.id.spinnerUser);
        etQuantity = findViewById(R.id.etQuantity);
        etDate = findViewById(R.id.etDate);
        Button btnSave = findViewById(R.id.btnSaveStockEntry);


        List<Product> products = ProductData.getInstance().getProductList();
        ArrayAdapter<Product> productAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, products);
        spinnerProduct.setAdapter(productAdapter);

        List<User> users = UserData.getInstance().getUsers();
        ArrayAdapter<User> userAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, users);
        spinnerUser.setAdapter(userAdapter);

        etDate.setOnClickListener(v -> showDatePicker());

        btnSave.setOnClickListener(v -> saveStockEntry());
    }

    private void showDatePicker() {
        final Calendar calendar = Calendar.getInstance();
        int y = calendar.get(Calendar.YEAR);
        int m = calendar.get(Calendar.MONTH);
        int d = calendar.get(Calendar.DAY_OF_MONTH);

        @SuppressLint("SetTextI18n") DatePickerDialog dialog = new DatePickerDialog(this,
                (view, year, month, dayOfMonth) -> {
                    month += 1; // months start at 0
                    etDate.setText(year + "-" + month + "-" + dayOfMonth);
                }, y, m, d);
        dialog.show();
    }

    private void saveStockEntry() {
        String productName = spinnerProduct.getText().toString().trim();
        String userName = spinnerUser.getText().toString().trim();
        String quantityStr = etQuantity.getText().toString().trim();
        String dateStr = etDate.getText().toString().trim();

        if (productName.isEmpty() || userName.isEmpty() || quantityStr.isEmpty() || dateStr.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }


        Product selectedProduct = null;
        for (Product p : ProductData.getInstance().getProductList()) {
            if (p.getName().equals(productName)) {
                selectedProduct = p;
                break;
            }
        }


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


        Date entryDate = new Date(); // default today
        try {
            String[] parts = dateStr.split("-");
            Calendar cal = Calendar.getInstance();
            cal.set(Calendar.YEAR, Integer.parseInt(parts[0]));
            cal.set(Calendar.MONTH, Integer.parseInt(parts[1]) - 1);
            cal.set(Calendar.DAY_OF_MONTH, Integer.parseInt(parts[2]));
            entryDate = cal.getTime();
        } catch (Exception ignored) {}


        StockEntry newEntry = new StockEntry();
        newEntry.setProduct(selectedProduct);
        newEntry.setUser(selectedUser);
        newEntry.setQuantity(quantity);
        newEntry.setDate(entryDate);

        StockEntryData.getInstance().addStockEntry(newEntry);

        Toast.makeText(this, "Stock entry added", Toast.LENGTH_SHORT).show();
        setResult(RESULT_OK);
        finish();
    }

}

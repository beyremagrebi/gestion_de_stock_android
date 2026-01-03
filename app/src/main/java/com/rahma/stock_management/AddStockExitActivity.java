package com.rahma.stock_management;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import com.google.android.material.textfield.TextInputEditText;
import com.rahma.stock_management.data.ProductData;
import com.rahma.stock_management.data.StockExitData;
import com.rahma.stock_management.data.UserData;
import com.rahma.stock_management.model.Product;
import com.rahma.stock_management.model.StockExit;
import com.rahma.stock_management.model.User;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Objects;

public class AddStockExitActivity extends AppCompatActivity {

    private MaterialAutoCompleteTextView spinnerProduct, spinnerUser;
    private TextInputEditText etQuantity, etDate;

    private List<Product> productList;
    private List<User> userList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_stock_exit);

        // Views
        spinnerProduct = findViewById(R.id.spinnerExitProduct);
        spinnerUser = findViewById(R.id.spinnerExitUser);
        etQuantity = findViewById(R.id.etExitQuantity);
        etDate = findViewById(R.id.etExitDate);
        MaterialButton btnSave = findViewById(R.id.btnSaveStockExit);

        // Load data
        productList = ProductData.getInstance().getProductList();
        userList = UserData.getInstance().getUsers();

        // Product adapter
        spinnerProduct.setAdapter(
                new android.widget.ArrayAdapter<>(
                        this,
                        android.R.layout.simple_dropdown_item_1line,
                        productList
                )
        );

        // User adapter
        spinnerUser.setAdapter(
                new android.widget.ArrayAdapter<>(
                        this,
                        android.R.layout.simple_dropdown_item_1line,
                        userList
                )
        );

        // Date picker
        etDate.setOnClickListener(v -> showDatePicker());

        // Save
        btnSave.setOnClickListener(v -> saveStockExit());
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();

        @SuppressLint("SetTextI18n") DatePickerDialog dialog = new DatePickerDialog(
                this,
                (view, year, month, day) -> {
                    month++;
                    etDate.setText(year + "-" + month + "-" + day);
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );
        dialog.show();
    }

    private void saveStockExit() {
        String productName = spinnerProduct.getText().toString();
        String userName = spinnerUser.getText().toString();
        String quantityStr = Objects.requireNonNull(etQuantity.getText()).toString().trim();
        String dateStr = Objects.requireNonNull(etDate.getText()).toString().trim();

        if (productName.isEmpty() || userName.isEmpty()
                || quantityStr.isEmpty() || dateStr.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        Product selectedProduct = null;
        for (Product p : productList) {
            if (p.toString().equals(productName)) {
                selectedProduct = p;
                break;
            }
        }

        User selectedUser = null;
        for (User u : userList) {
            if (u.toString().equals(userName)) {
                selectedUser = u;
                break;
            }
        }

        if (selectedProduct == null || selectedUser == null) {
            Toast.makeText(this, "Invalid selection", Toast.LENGTH_SHORT).show();
            return;
        }

        int quantity;
        try {
            quantity = Integer.parseInt(quantityStr);
        } catch (Exception e) {
            Toast.makeText(this, "Invalid quantity", Toast.LENGTH_SHORT).show();
            return;
        }


        Date exitDate;
        try {
            String[] parts = dateStr.split("-");
            Calendar cal = Calendar.getInstance();
            cal.set(Integer.parseInt(parts[0]),
                    Integer.parseInt(parts[1]) - 1,
                    Integer.parseInt(parts[2]));
            exitDate = cal.getTime();
        } catch (Exception e) {
            exitDate = new Date();
        }


        StockExit exit = new StockExit();
        exit.setProduct(selectedProduct);
        exit.setUser(selectedUser);
        exit.setQuantity(quantity);
        exit.setDate(exitDate);


        StockExitData.getInstance().addStockExit(exit);

        Toast.makeText(this, "Stock exit added", Toast.LENGTH_SHORT).show();
        setResult(RESULT_OK);
        finish();
    }
}

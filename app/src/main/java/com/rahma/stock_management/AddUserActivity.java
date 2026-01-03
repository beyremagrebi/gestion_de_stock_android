package com.rahma.stock_management;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.rahma.stock_management.data.UserData;
import com.rahma.stock_management.model.User;

public class AddUserActivity extends AppCompatActivity {

    private EditText etName, etEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_user);

        etName = findViewById(R.id.etUserName);
        etEmail = findViewById(R.id.etUserEmail);
        MaterialButton btnSave = findViewById(R.id.btnSaveUser);

        btnSave.setOnClickListener(v -> saveUser());
    }

    private void saveUser() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();

        if (name.isEmpty() || email.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        long newId = UserData.getInstance().getUsers().size() + 1;
        User newUser = new User(newId, name, email,R.drawable.people);
        UserData.getInstance().addUser(newUser);

        Toast.makeText(this, "User added", Toast.LENGTH_SHORT).show();
        setResult(RESULT_OK);
        finish();
    }
}

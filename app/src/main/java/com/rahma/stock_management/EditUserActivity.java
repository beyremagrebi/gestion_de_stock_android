package com.rahma.stock_management;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.rahma.stock_management.data.UserData;
import com.rahma.stock_management.model.User;

public class EditUserActivity extends AppCompatActivity {

    private EditText etName, etEmail;
    private int userPosition;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_user);

        etName = findViewById(R.id.eetUserName);
        etEmail = findViewById(R.id.eetUserEmail);
        MaterialButton btnSave = findViewById(R.id.ebtnSaveUser);


        userPosition = getIntent().getIntExtra("position", -1);
        if (userPosition == -1) {
            Toast.makeText(this, "Invalid user", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }


        User user = UserData.getInstance().getUsers().get(userPosition);
        etName.setText(user.getName());
        etEmail.setText(user.getEmail());

        btnSave.setOnClickListener(v -> saveChanges());
    }

    private void saveChanges() {
        String newName = etName.getText().toString().trim();
        String newEmail = etEmail.getText().toString().trim();

        if (newName.isEmpty() || newEmail.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        User oldUser = UserData.getInstance().getUsers().get(userPosition);


        User updatedUser = new User(oldUser.getId(), newName, newEmail, oldUser.getImageResId());
        UserData.getInstance().updateUser(userPosition, updatedUser);

        Toast.makeText(this, "User updated", Toast.LENGTH_SHORT).show();


        setResult(RESULT_OK);
        finish();
    }
}

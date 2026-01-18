package com.example.cpf;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Register extends AppCompatActivity {

    EditText etUsername, etEmail, etPassword;
    Button btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etUsername = findViewById(R.id.etUsername);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> {
            if (etUsername.getText().toString().isEmpty() ||
                    etEmail.getText().toString().isEmpty() ||
                    etPassword.getText().toString().isEmpty()) {

                Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show();
            } else {
                // TODO: Call backend register API
                Toast.makeText(this, "Registration successful (demo)", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}

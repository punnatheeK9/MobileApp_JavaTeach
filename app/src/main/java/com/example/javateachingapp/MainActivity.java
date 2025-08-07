package com.example.javateachingapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    TextInputEditText emailText, usernameText, passwordText, confirmText;
    Button signup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        emailText = findViewById(R.id.emailText);
        usernameText = findViewById(R.id.usernameText);
        passwordText = findViewById(R.id.passwordText);
        confirmText = findViewById(R.id.confirmText);
        signup = findViewById(R.id.signupBtn);
        signup.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        String email = emailText.getText().toString().trim();
        String username = usernameText.getText().toString().trim();
        String password = passwordText.getText().toString().trim();
        String confirm = confirmText.getText().toString().trim();

        boolean isValid = true;

        // Email validation
        if (email.isEmpty()) {
            emailText.setError("กรุณาใส่ Email");
            isValid = false;
        } else if (!isValidEmail(email)) {
            emailText.setError("อีเมลไม่ตรงตาม format");
            isValid = false;
        } else {
            emailText.setError(null);
        }

        // Username validation
        if (username.isEmpty()) {
            usernameText.setError("กรุณาใส่ Username");
            isValid = false;
        } else if (username.length() < 3 || username.length() > 15) {
            usernameText.setError("Username ต้องมีความยาวมากกว่า 3 ตัวอักษรแต่ไม่เกิน 15 ตัวอักษร");
            isValid = false;
        } else if (!isValidUsername(username)) {
            usernameText.setError("Username ต้องมีตัวอักษร a-z, A-Z, 0-9, หรือ _ เท่านั้น");
            isValid = false;
        } else {
            usernameText.setError(null);
        }

        // Password validation
        if (password.isEmpty()) {
            passwordText.setError("กรุณาใส่ Password");
            isValid = false;
        } else if (password.length() <= 6) {
            passwordText.setError("Password ต้องมีความยาวมากกว่า 6 ตัวอักษร");
            isValid = false;
        } else if (!isValidPassword(password)) {
            passwordText.setError("Password ต้องมีตัวอักษรตัวใหญ่, ตัวอักษรตัวเล็ก, ตัวเลข อย่างน้อยอย่างละ 1 ตัว");
            isValid = false;
        } else {
            passwordText.setError(null);
        }

        // Confirm password validation
        if (confirm.isEmpty()) {
            confirmText.setError("กรุณาใส่ Confirm Password");
            isValid = false;
        } else if (!password.equals(confirm)) {
            confirmText.setError("ใส่ Confirm Password ไม่ถูกต้อง");
            isValid = false;
        } else {
            confirmText.setError(null);
        }

        // Insert data into the database if all fields are valid
        if (isValid) {
            UserDAO userDAO = new UserDAO(view.getContext());
            long result = userDAO.insertUser(username, email, password);
            Intent intent = new Intent(this, LoginActivity.class);

            if (result != -1) {
                Toast.makeText(view.getContext(), "Sign-up successful!", Toast.LENGTH_SHORT).show();
                startActivity(intent);
            } else {
                Toast.makeText(view.getContext(), "Error inserting user into database.", Toast.LENGTH_SHORT).show();
            }
        }
    }

    public boolean isValidEmail(String email) {
        return email != null && Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }

    public boolean isValidUsername(String username) {
        return username != null && username.matches("^[a-zA-Z0-9_]{3,15}$");
    }

    public boolean isValidPassword(String password) {
        return password != null && password.matches("^(?=.*[A-Z])(?=.*\\d).{6,}$");
    }

}




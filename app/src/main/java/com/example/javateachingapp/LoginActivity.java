package com.example.javateachingapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

public class LoginActivity extends AppCompatActivity implements View.OnClickListener{

    TextInputEditText usernameText, passwordText;
    Button login;
    DatabaseHelper dbHelper = new DatabaseHelper(this);
    TextView signup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        usernameText = findViewById(R.id.usernameText);
        passwordText = findViewById(R.id.passwordText);
        signup = findViewById(R.id.signup);
        login = findViewById(R.id.loginBtn);
        login.setOnClickListener(this);
        signup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }

    @Override
    public void onClick(View view) {
        String username = usernameText.getText().toString().trim();
        String password = passwordText.getText().toString().trim();
        int userId = dbHelper.getUserId(username);

        if(username.isEmpty()) {
            usernameText.setError("กรุณาใส่ Username");
        } else if(password.isEmpty()) {
            passwordText.setError("กรุณาใส่ Password");
        } else {
            UserDAO userDAO = new UserDAO(this);
            boolean isValid = userDAO.checkUserCredentials(username, password);

            if (isValid) {
                SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putInt("userId", userId);
                editor.putString("username", username);
                editor.apply();

                Toast.makeText(this, "Welcome " + username + "!", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(this, LessonActivity.class);
                startActivity(intent);
            } else if (!userDAO.doesUsernameExist(username)) {
                Toast.makeText(this, "ไม่พบ Username กรุณา Sign Up ก่อนเข้าใช้งาน", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Username หรือ Password ไม่ถูกต้อง", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
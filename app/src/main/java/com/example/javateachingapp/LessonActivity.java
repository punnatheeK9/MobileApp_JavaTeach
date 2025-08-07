package com.example.javateachingapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LessonActivity extends AppCompatActivity implements View.OnClickListener{

    Button btnLesson1, btnLesson2, btnLesson3, btnLesson4, btnLesson5, logout;
    LinearLayout btnQuiz, btnSummary;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lesson);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnLesson1 = findViewById(R.id.btnLesson1);
        btnLesson2 = findViewById(R.id.btnLesson2);
        btnLesson3 = findViewById(R.id.btnLesson3);
        btnLesson4 = findViewById(R.id.btnLesson4);
        btnLesson5 = findViewById(R.id.btnLesson5);
        btnQuiz = findViewById(R.id.btnquiz);
        btnSummary = findViewById(R.id.btnsummary);
        logout = findViewById(R.id.logoutBtn);
        btnLesson1.setOnClickListener(this);
        btnLesson2.setOnClickListener(this);
        btnLesson3.setOnClickListener(this);
        btnLesson4.setOnClickListener(this);
        btnLesson5.setOnClickListener(this);
        btnQuiz.setOnClickListener(this);
        btnSummary.setOnClickListener(this);
        logout.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        int id = view.getId();

        if (id == R.id.btnLesson1) {
            Intent intent = new Intent(this, Lesson1_Activity.class);
            startActivity(intent);
        } else if (id == R.id.btnLesson2) {
            Intent intent = new Intent(this, Lesson2_Activity.class);
            startActivity(intent);
        } else if (id == R.id.btnLesson3) {
            Intent intent = new Intent(this, Lesson3_Activity.class);
            startActivity(intent);
        } else if (id == R.id.btnLesson4) {
            Intent intent = new Intent(this, Lesson4_Activity.class);
            startActivity(intent);
        } else if (id == R.id.btnLesson5) {
            Intent intent = new Intent(this, Lesson5_Activity.class);
            startActivity(intent);
        } else if (id == R.id.btnquiz) {
            Intent intent = new Intent(this, QuizActivity.class);
            startActivity(intent);
        } else if (id == R.id.btnsummary) {
            Intent intent = new Intent(this, SummaryActivity.class);
            startActivity(intent);
        } else if (id == R.id.logoutBtn) {
            showLogoutDialog();
        }
    }

    private void showLogoutDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Logout Confirmation");
        builder.setMessage("คุณต้องการ Log Out ใช่หรือไม่?");
        builder.setPositiveButton("ใช่", (dialog, which) -> {
            SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.clear();
            editor.apply();

            Intent intent = new Intent(this, LoginActivity.class);
            startActivity(intent);
        });
        builder.setNegativeButton("ไม่", (dialog, which) -> {
            dialog.dismiss();
        });

        AlertDialog alertDialog = builder.create();
        alertDialog.show();
    }
}
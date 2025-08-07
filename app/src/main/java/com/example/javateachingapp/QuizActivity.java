package com.example.javateachingapp;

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

public class QuizActivity extends AppCompatActivity implements View.OnClickListener{

    Button btnQuiz1, btnQuiz2, btnQuiz3, btnQuiz4, btnQuiz5, logout;
    LinearLayout btnLesson, btnSummary;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_quiz);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btnQuiz1 =findViewById(R.id.btnquiz1);
        btnQuiz2 =findViewById(R.id.btnquiz2);
        btnQuiz3 =findViewById(R.id.btnquiz3);
        btnQuiz4 =findViewById(R.id.btnquiz4);
        btnQuiz5 =findViewById(R.id.btnquiz5);
        btnLesson = findViewById(R.id.btnlesson);
        btnSummary = findViewById(R.id.btnsummary);
        logout = findViewById(R.id.logoutBtn);
        btnQuiz1.setOnClickListener(this);
        btnQuiz2.setOnClickListener(this);
        btnQuiz3.setOnClickListener(this);
        btnQuiz4.setOnClickListener(this);
        btnQuiz5.setOnClickListener(this);
        btnLesson.setOnClickListener(this);
        btnSummary.setOnClickListener(this);
        logout.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        int id = view.getId();

        if (id == R.id.btnquiz1) {
            Intent intent = new Intent(this, Quiz1_Activity.class);
            startActivity(intent);
        } else if (id == R.id.btnquiz2) {
            Intent intent = new Intent(this, Quiz2_Activity.class);
            startActivity(intent);
        } else if (id == R.id.btnquiz3) {
            Intent intent = new Intent(this, Quiz3_Activity.class);
            startActivity(intent);
        } else if (id == R.id.btnquiz4) {
            Intent intent = new Intent(this, Quiz4_Activity.class);
            startActivity(intent);
        } else if (id == R.id.btnquiz5) {
            Intent intent = new Intent(this, Quiz5_Activity.class);
            startActivity(intent);
        } else if (id == R.id.btnlesson) {
            Intent intent = new Intent(this, LessonActivity.class);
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
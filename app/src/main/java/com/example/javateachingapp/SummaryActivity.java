package com.example.javateachingapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SummaryActivity extends AppCompatActivity {

    Button quiz1,quiz2,quiz3,quiz4,quiz5,logout;
    LinearLayout btnLesson,btnQuiz;
    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_summary);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        quiz1 = findViewById(R.id.btnQuiz1);
        quiz2 = findViewById(R.id.btnQuiz2);
        quiz3 = findViewById(R.id.btnQuiz3);
        quiz4 = findViewById(R.id.btnQuiz4);
        quiz5 = findViewById(R.id.btnQuiz5);
        btnLesson =findViewById(R.id.btnlesson);
        btnQuiz = findViewById(R.id.btnquiz);
        logout = findViewById(R.id.logoutBtn);
        logout.setOnClickListener(view -> {
            showLogoutDialog();
        });
        btnLesson.setOnClickListener(view -> {
            Intent intent = new Intent(this, LessonActivity.class);
            startActivity(intent);
        });
        btnQuiz.setOnClickListener(view -> {
            Intent intent = new Intent(this, QuizActivity.class);
            startActivity(intent);
        });

        SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        int userId = sharedPreferences.getInt("userId", -1);

        ScoreDAO scoreDAO = new ScoreDAO(this);

        quiz1.setText("แบบทดสอบที่ 1 ชนิดข้อมูล     คะแนนที่ได้ " + scoreDAO.getScore
                (userId, "Quiz1") + "/10");
        quiz2.setText("แบบทดสอบที่ 2 ตัวแปร     คะแนนที่ได้ " + scoreDAO.getScore
                (userId, "Quiz2") + "/10");
        quiz3.setText("แบบทดสอบที่ 3 ตัวดำเนินการ     คะแนนที่ได้ " + scoreDAO.getScore
                (userId, "Quiz3") + "/10");
        quiz4.setText("แบบทดสอบที่ 4 คำสั่งควบคุม     คะแนนที่ได้ " + scoreDAO.getScore
                (userId, "Quiz4") + "/10");
        quiz5.setText("แบบทดสอบที่ 5 ฟังก์ชัน     คะแนนที่ได้ " + scoreDAO.getScore
                (userId, "Quiz5") + "/10");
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

    private void showScore(ScoreDAO scoreDAO, int userId, String quizId) {
        int score = scoreDAO.getScore(userId, quizId); // Fetch score from the database
    }
}
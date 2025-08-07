package com.example.javateachingapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Quiz4_Activity extends AppCompatActivity {

    String[] correctAnswers = {
            "ใช้ควบคุมการไหลของโปรแกรมตามเงื่อนไข",
            "เมื่อเงื่อนไขในคำสั่ง if เป็นเท็จ",
            "เลือกกรณีที่แตกต่างกันตามค่าของตัวแปร",
            "สามารถใช้กับชนิดข้อมูล String ได้",
            "ทำงานก่อนแล้วจึงตรวจสอบเงื่อนไข",
            "for",
            "ออกจากลูปหรือคำสั่ง switch",
            "ข้ามการวนลูปในรอบนั้นแล้วไปยังรอบถัดไป",
            "ใช้เลือกทำงานตามเงื่อนไขที่เป็นจริงหรือเท็จ",
            "for(int i = 0; i < 10; i++)"
    };

    Button back,submit;
    String quizId = "Quiz4";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_quiz4);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        int userId = sharedPreferences.getInt("userId", -1);

        RadioGroup[] questionGroups = new RadioGroup[] {
                findViewById(R.id.rdGroup1),
                findViewById(R.id.rdGroup2),
                findViewById(R.id.rdGroup3),
                findViewById(R.id.rdGroup4),
                findViewById(R.id.rdGroup5),
                findViewById(R.id.rdGroup6),
                findViewById(R.id.rdGroup7),
                findViewById(R.id.rdGroup8),
                findViewById(R.id.rdGroup9),
                findViewById(R.id.rdGroup10)
        };

        submit = findViewById(R.id.answerBtn);
        submit.setOnClickListener(view -> {
            int score = 0;
            boolean allQuestionsAnswered = true;

            for (int i = 0; i < questionGroups.length; i++) {
                int selectedId = questionGroups[i].getCheckedRadioButtonId();

                if (selectedId != -1) {
                    RadioButton selectedOption = findViewById(selectedId);
                    String userAnswer = selectedOption.getText().toString();

                    if (userAnswer.equals(correctAnswers[i])) {
                        score++;
                    }
                } else {
                    Toast.makeText(this, "คุณยังไม่ได้เลือกคำตอบข้อที่ " + (i + 1), Toast.LENGTH_SHORT).show();
                    allQuestionsAnswered = false;
                }
            }

            if (allQuestionsAnswered) {
                ScoreDAO scoreDAO = new ScoreDAO(this);
                try {
                    scoreDAO.saveScore(userId, quizId, score);
                    LayoutInflater inflater = getLayoutInflater();
                    View customToastView = inflater.inflate(R.layout.custom_toast, findViewById(android.R.id.content), false);
                    Toast toast = new Toast(this);
                    toast.setDuration(Toast.LENGTH_LONG);
                    toast.setView(customToastView);
                    toast.show();
                    finish();
                } catch (Exception e) {
                    Log.e("Debug", "Error saving score: " + e.getMessage());
                    Toast.makeText(this, "Error", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "กรุณาตอบคำถามให้ครบทุกข้อก่อนส่งคำตอบ", Toast.LENGTH_SHORT).show();
            }
        });

        back = findViewById(R.id.backBtn);
        back.setOnClickListener(view -> {
            Intent intent = new Intent(this, QuizActivity.class);
            startActivity(intent);
        });
    }
}
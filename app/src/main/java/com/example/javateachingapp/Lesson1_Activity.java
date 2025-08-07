package com.example.javateachingapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Lesson1_Activity extends AppCompatActivity {

    Button back,next;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lesson1);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        back = findViewById(R.id.backBtn);
        next = findViewById(R.id.nextBtn);
        back.setOnClickListener(v -> {
            Intent intent = new Intent(this, LessonActivity.class);
            startActivity(intent);
        });
        next.setOnClickListener(v -> {
            Intent intent = new Intent(this, Lesson2_Activity.class);
            startActivity(intent);
        });
    }
}
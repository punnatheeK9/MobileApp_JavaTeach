package com.example.javateachingapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class ScoreDAO {
    private DatabaseHelper dbHelper;

    public ScoreDAO(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    public void saveScore(int user_id, String quiz_id, int score) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("user_id", user_id);
        values.put("quiz_id", quiz_id);
        values.put("score", score);

        db.insertWithOnConflict("scores", null, values, SQLiteDatabase.CONFLICT_REPLACE);
        db.close();
    }


    public int getScore(int userId, String quizId) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        String query = "SELECT score FROM scores WHERE user_id = ? AND quiz_id = ?";
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(userId), quizId});

        int score = 0; // Default to 0 if no record exists
        if (cursor.moveToFirst()) {
            score = cursor.getInt(cursor.getColumnIndex("score"));
        }

        cursor.close();
        db.close();
        return score;
    }


}

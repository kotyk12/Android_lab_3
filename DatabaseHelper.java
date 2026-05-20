package com.example.android_lab_3;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME    = "lab3.db";
    private static final int    DB_VERSION = 1;

    public  static final String TABLE   = "records";
    public  static final String COL_ID      = "_id";
    public  static final String COL_TEXT    = "text";
    public  static final String COL_FONT    = "font";
    public  static final String COL_DATE    = "created_at";

    private static final String CREATE_TABLE =
            "CREATE TABLE " + TABLE + " (" +
                    COL_ID   + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COL_TEXT + " TEXT NOT NULL, " +
                    COL_FONT + " TEXT NOT NULL, " +
                    COL_DATE + " DATETIME DEFAULT CURRENT_TIMESTAMP)";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

    public long insertRecord(String text, String fontName) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_TEXT, text);
        cv.put(COL_FONT, fontName);
        long id = db.insert(TABLE, null, cv);
        db.close();
        return id;
    }

    public List<String> getAllRecords() {
        List<String> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE,
                new String[]{COL_ID, COL_TEXT, COL_FONT, COL_DATE},
                null, null, null, null,
                COL_DATE + " DESC");

        if (cursor.moveToFirst()) {
            do {
                int    id   = cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID));
                String text = cursor.getString(cursor.getColumnIndexOrThrow(COL_TEXT));
                String font = cursor.getString(cursor.getColumnIndexOrThrow(COL_FONT));
                String date = cursor.getString(cursor.getColumnIndexOrThrow(COL_DATE));
                list.add("#" + id + "  [" + font + "]  " + text + "\n" + date);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }

    public void clearAll() {
        SQLiteDatabase db = getWritableDatabase();
        db.delete(TABLE, null, null);
        db.close();
    }
}
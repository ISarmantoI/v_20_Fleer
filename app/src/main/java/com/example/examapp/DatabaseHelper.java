package com.example.examapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "app_database.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_USERS = "users";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_LOGIN = "login";
    public static final String COLUMN_PASSWORD = "password";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_USERS + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_LOGIN + " TEXT, " +
                COLUMN_PASSWORD + " TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        onCreate(db);
    }

    /**
     * Очищает таблицу users и сохраняет нового пользователя.
     */
    public void saveUser(String login, String password) {
        SQLiteDatabase db = getWritableDatabase();
        db.delete(TABLE_USERS, null, null);

        ContentValues values = new ContentValues();
        values.put(COLUMN_LOGIN, login);
        values.put(COLUMN_PASSWORD, password);
        db.insert(TABLE_USERS, null, values);
        // db.close() намеренно не вызывается, чтобы Database Inspector видел БД
    }

    /**
     * Возвращает логин последнего сохранённого пользователя.
     * Если данных нет - возвращает "Username".
     */
    public String getLogin() {
        SQLiteDatabase db = getReadableDatabase();
        String login = "Username";

        Cursor cursor = db.query(TABLE_USERS, new String[]{COLUMN_LOGIN},
                null, null, null, null, COLUMN_ID + " DESC");

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                int idx = cursor.getColumnIndex(COLUMN_LOGIN);
                if (idx != -1) {
                    String value = cursor.getString(idx);
                    if (value != null && !value.trim().isEmpty()) {
                        login = value;
                    }
                }
            }
            cursor.close();
        }
        return login;
    }
}

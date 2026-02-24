package com.example.castle2;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;
import android.database.Cursor;

import java.util.ArrayList;

/**
 * Помощник для работы с базой данных пользователей.
 */
public class DatabaseHelper extends SQLiteOpenHelper {

    // Название базы данных и версия
    private static final String DATABASE_NAME = "users.db";
    private static final int DATABASE_VERSION = 1;

    // Названия таблицы и колонок
    public static final String TABLE_USERS = "users";
    public static final String COLUMN_NAME = "name";
    public static final String COLUMN_PASSWORD = "password";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    /**
     * Создается при первом запуске базы данных.
     */
    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_USERS_TABLE = "CREATE TABLE " + TABLE_USERS + " (" +
                COLUMN_NAME + " TEXT PRIMARY KEY, " +
                COLUMN_PASSWORD + " TEXT" + ")";
        db.execSQL(CREATE_USERS_TABLE);

        // Добавим по умолчанию двух пользователей
        addUser(db, "anna", "1234");
        addUser(db, "ivan", "1111");
    }

    // Вспомогательный метод для добавления пользователя без закрытия базы
    private void addUser(SQLiteDatabase db, String name, String password) {
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, name);
        values.put(COLUMN_PASSWORD, password);
        db.insert(TABLE_USERS, null, values);
    }

    /**
     * Общий метод для добавления пользователя.
     */
    public void addUser(String name, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        addUser(db, name, password);
        db.close();
    }

    /**
     * Получает пользователя по имени.
     */
    public User getUser(String name) {
        SQLiteDatabase db = this.getReadableDatabase();
        User user = null;
        Cursor cursor = db.query(TABLE_USERS, null, COLUMN_NAME + "=?", new String[]{name},
                null, null, null);
        if (cursor.moveToFirst()) {
            String password = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PASSWORD));
            user = new User(name, password);
        }
        cursor.close();
        db.close();
        return user;
    }

    /**
     * Получает всех пользователей в базе данных.
     */
    public ArrayList<User> getAllUsers() {
        ArrayList<User> users = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, null, null, null,
                null, null, null);
        if (cursor.moveToFirst()) {
            do {
                String name = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAME));
                String password = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PASSWORD));
                users.add(new User(name, password));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return users;
    }

    /**
     * Обновляет базу данных при версии обновления.
     */
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Для простоты - удаляем таблицу и создаем заново
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        onCreate(db);
    }
}
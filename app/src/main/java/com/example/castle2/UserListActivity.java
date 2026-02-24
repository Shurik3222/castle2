package com.example.castle2;

import android.app.AlertDialog;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.text.InputType;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class UserListActivity extends AppCompatActivity {

    private ListView listView;
    private ArrayList<String> userDisplayList;
    private ArrayAdapter<String> adapter;
    private Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_list);

        listView = findViewById(R.id.listView);
        btnBack = findViewById(R.id.btnBackFromList);

        userDisplayList = new ArrayList<>();
        fillUserDisplayList();

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, userDisplayList);
        listView.setAdapter(adapter);

        // Обработка клика по элементу списка
        listView.setOnItemClickListener((parent, view, position, id) -> {
            String selectedName = userDisplayList.get(position);

            // Получить пользователя из базы по имени
            User selectedUser = getUserFromDatabase(selectedName);
            if (selectedUser != null) {
                showPasswordDialog(selectedUser);
            } else {
                Toast.makeText(this, "Пользователь не найден", Toast.LENGTH_SHORT).show();
            }
        });

        // Обработка кнопки "Назад"
        btnBack.setOnClickListener(v -> finish());
    }

    // Обновляем список при возвращении
    @Override
    protected void onResume() {
        super.onResume();
        fillUserDisplayList();
        adapter.notifyDataSetChanged();
    }

    // Заполняем список имен
    private void fillUserDisplayList() {
        userDisplayList.clear();

        // Получить всех пользователей из базы и добавить их имена в список
        SQLiteDatabase db = new DatabaseHelper(this).getReadableDatabase();
        Cursor cursor = db.query(
                DatabaseHelper.TABLE_USERS,
                new String[]{DatabaseHelper.COLUMN_NAME},
                null, null, null, null, null);

        while (cursor.moveToNext()) {
            String name = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_NAME));
            userDisplayList.add(name);
        }
        cursor.close();
        db.close();
    }

    // Получение пользователя по имени из базы данных
    private User getUserFromDatabase(String username) {
        SQLiteDatabase db = new DatabaseHelper(this).getReadableDatabase();

        Cursor cursor = db.query(
                DatabaseHelper.TABLE_USERS,
                null,
                DatabaseHelper.COLUMN_NAME + "=?",
                new String[]{username},
                null, null, null
        );

        User user = null;
        if (cursor.moveToFirst()) {
            String name = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_NAME));
            String password = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_PASSWORD));
            user = new User(name, password);
        }
        cursor.close();
        db.close();
        return user;
    }

    // Диалог для ввода пароля
    private void showPasswordDialog(User user) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Введите пароль для " + user.name);

        final EditText input = new EditText(this);
        input.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        builder.setView(input);

        builder.setPositiveButton("ОК", (dialog, which) -> {
            String enteredPassword = input.getText().toString();
            if (user.password.equals(enteredPassword)) {
                proceedToNextPage(user);
            } else {
                Toast.makeText(this, "Неверный пароль", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Отмена", (dialog, which) -> dialog.cancel());

        builder.show();
    }

    // Переход на следующий экран
    private void proceedToNextPage(User user) {
        Intent intent = new Intent(this, NextActivity.class);
        intent.putExtra("username", user.name);
        startActivity(intent);
    }
}
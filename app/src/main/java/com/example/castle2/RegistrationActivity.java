package com.example.castle2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import com.example.castle2.DatabaseHelper;
import android.widget.Toast;

public class RegistrationActivity extends AppCompatActivity {

    private EditText etName, etPassword;
    private Button btnAddUser, btnShowUsers, btnBack;

    private DatabaseHelper dbHelper; // добавьте сюда

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        etName = findViewById(R.id.etName);
        etPassword = findViewById(R.id.etPassword);
        btnAddUser = findViewById(R.id.btnAddUser);
        btnShowUsers = findViewById(R.id.btnShowUsers);
        btnBack = findViewById(R.id.btnBack);

        // Инициализация базы
        dbHelper = new DatabaseHelper(this);

        // Обработка добавления пользователя
        btnAddUser.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (!name.isEmpty() && !password.isEmpty()) {
                // Проверка, есть ли уже пользователь
                User existingUser = dbHelper.getUser(name);
                if (existingUser == null) {
                    // Добавляем нового
                    dbHelper.addUser(name, password);
                    Toast.makeText(this, "Пользователь добавлен", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Пользователь уже есть", Toast.LENGTH_SHORT).show();
                }
                etName.setText("");
                etPassword.setText("");
            }
        });

        // Обработка перехода к списку пользователей
        btnShowUsers.setOnClickListener(v -> {
            Intent intent = new Intent(RegistrationActivity.this, UserListActivity.class);
            startActivity(intent);
        });

        // Обработка кнопки "Назад"
        btnBack.setOnClickListener(v -> finish());
    }
}
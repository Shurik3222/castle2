package com.example.castle2;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {
    private Button buttonLogin; // "Войти"
    private Button buttonRegister; // "Регистрация"

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        buttonLogin = findViewById(R.id.button); // "Войти"
        buttonRegister = findViewById(R.id.button2); // "Регистрация"

        // Переход в UserList по кнопке "Войти"
        buttonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, com.example.castle2.UserListActivity.class);
                startActivity(intent);
            }
        });

        // Переход в Registration по кнопке "Регистрация"
        buttonRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, com.example.castle2.RegistrationActivity.class);
                startActivity(intent);
            }
        });
    }
}
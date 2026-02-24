package com.example.castle2;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class NextActivity extends AppCompatActivity {

    private Button buttonBack;
    private Button buttonSettings;
    private Button toggleButton;
    private TextView statusTextView;

    // Переменная для хранения текущего статуса
    private boolean isOpen = false; // изначально закрыт

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_next); // замените на имя вашего файла разметки

        // Инициализация кнопок по ID
        buttonBack = findViewById(R.id.button);
        buttonSettings = findViewById(R.id.button2);
        toggleButton = findViewById(R.id.openButton); // убедитесь, что у вас есть такой id
        statusTextView = findViewById(R.id.statusTextView);

        // Обработка нажатия кнопки "Назад"
        buttonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(NextActivity.this, com.example.castle2.RegistrationActivity.class);
                startActivity(intent);
                finish();
            }
        });

        // Изначальное состояние
        updateButtonAndStatus();

        // Обработка нажатия кнопки "Открыть"/"Закрыть"
        toggleButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Переключаем статус
                isOpen = !isOpen;
                updateButtonAndStatus();
            }
        });
    }

    // Метод для обновления текста кнопки и статуса
    private void updateButtonAndStatus() {
        if (isOpen) {
            // Если открыт, показываем "Закрыть"
            toggleButton.setText("Закрыть");
            statusTextView.setText("Открыт");
            statusTextView.setTextColor(Color.parseColor("#4CAF50")); // зеленый цвет
        } else {
            // Если закрыт, показываем "Открыть"
            toggleButton.setText("Открыть");
            statusTextView.setText("Закрыт");
            statusTextView.setTextColor(Color.parseColor("#F44336")); // красный цвет, или любой другой по желанию
        }
    }
}
package com.example.myfirstapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;  // Используем EditText для редактирования
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.SwitchCompat;
import java.util.List;

public class DetailsActivity extends AppCompatActivity {
    DatabaseHelper dbHelper;
    Task currentTask;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        // Инициализация DatabaseHelper
        dbHelper = new DatabaseHelper(this);
        int taskId = getIntent().getIntExtra("TASK_ID", -1);

        // Поля для редактирования
        EditText etTitle = findViewById(R.id.etTaskTitle);  // Используем EditText для редактирования
        EditText etDesc = findViewById(R.id.etTaskDesc);    // Используем EditText для редактирования

        try {
            currentTask = findTaskById(taskId);
            if (currentTask != null) {
                // Устанавливаем данные в EditText
                etTitle.setText(currentTask.getTitle());
                etDesc.setText(currentTask.getDescription());
            } else {
                Toast.makeText(this, "❌ Задача не найдена!", Toast.LENGTH_LONG).show();
                finish();
            }
        } catch (Exception e) {
            Toast.makeText(this, "💥 Ошибка загрузки: " + e.getMessage(), Toast.LENGTH_LONG).show();
            finish();
        }

        // Переключатель темной темы
        SwitchCompat switchNightMode = findViewById(R.id.switchNightMode);

        // Установить состояние переключателя в зависимости от текущей темы
        switchNightMode.setChecked(AppCompatDelegate.getDefaultNightMode() == AppCompatDelegate.MODE_NIGHT_YES);

        // Логика переключения между светлой и темной темой
        switchNightMode.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                // Включаем темную тему
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            } else {
                // Включаем светлую тему
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            }
        });

        // Кнопка Удалить
        Button btnDeleteTask = findViewById(R.id.btnDeleteTask);
        btnDeleteTask.setOnClickListener(v -> {
            try {
                if (dbHelper.deleteTask(currentTask.getId())) {
                    Toast.makeText(this, "🗑️ Задача удалена!", Toast.LENGTH_SHORT).show();
                    setResult(RESULT_OK);
                    finish();
                } else {
                    Toast.makeText(this, "❌ Ошибка удаления!", Toast.LENGTH_SHORT).show();
                }
            } catch (Exception e) {
                Toast.makeText(this, "💥 Ошибка БД: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

        // Кнопка Редактировать (заглушка)
        Button btnEditTask = findViewById(R.id.btnEditTask);
        btnEditTask.setOnClickListener(v -> {
            Toast.makeText(this, "✏️ Редактирование - самостоятельное задание!", Toast.LENGTH_SHORT).show();
        });

        // Кнопка для сохранения изменений
        Button btnSaveChanges = findViewById(R.id.btnSaveChanges);  // Кнопка для сохранения
        btnSaveChanges.setOnClickListener(v -> {
            String updatedTitle = etTitle.getText().toString().trim();
            String updatedDesc = etDesc.getText().toString().trim();

            // Проверка на пустые поля
            if (updatedTitle.isEmpty() || updatedDesc.isEmpty()) {
                Toast.makeText(this, "❌ Пожалуйста, заполните все поля!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Обновление задачи
            currentTask.setTitle(updatedTitle);
            currentTask.setDescription(updatedDesc);

            // Сохранение изменений в базе данных
            if (dbHelper.updateTask(currentTask)) {
                Toast.makeText(this, "✅ Задача обновлена!", Toast.LENGTH_SHORT).show();
                finish();  // Закрываем экран после сохранения
            } else {
                Toast.makeText(this, "❌ Ошибка сохранения изменений", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Метод для поиска задачи по ID
    private Task findTaskById(int id) {
        List<Task> allTasks = dbHelper.getAllTasks();
        for (Task task : allTasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }
}
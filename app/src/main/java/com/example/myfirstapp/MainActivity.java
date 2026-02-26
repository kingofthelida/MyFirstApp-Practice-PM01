package com.example.myfirstapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.AdapterView;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Найти ListView по ID
        ListView lvScreens = findViewById(R.id.lvScreens);

        // Массив пунктов меню (экраны/действия)
        String[] screens = {
                "Открыть профиль",
                "Открыть экран с расчётом",
                "Открыть экран настроек"
        };

        // Адаптер для отображения строк в ListView
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                screens
        );

        // Привязка адаптера к ListView
        lvScreens.setAdapter(adapter);

        // Обработчик клика по элементу списка
        lvScreens.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                // Переход в зависимости от выбранной позиции в списке
                if (position == 0) {
                    // Открыть ProfileActivity
                    Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
                    startActivity(intent);
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left); // Добавляем анимацию
                } else if (position == 1) {
                    // Открыть CalcActivity (расчёты)
                    Intent intent = new Intent(MainActivity.this, CalcActivity.class);
                    startActivity(intent);
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left); // Добавляем анимацию
                } else if (position == 2) {
                    // Открыть SettingsActivity (настройки)
                    Intent intent = new Intent(MainActivity.this, SettingsActivity.class);
                    startActivity(intent);
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left); // Добавляем анимацию
                }
            }
        });
    }
}
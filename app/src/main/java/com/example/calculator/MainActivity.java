package com.example.calculator;

import android.content.res.Configuration;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView display;
    private TextView themeLabel;
    private StringBuilder input = new StringBuilder();
    private static final String KEY_DISPLAY = "key_display";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        display = findViewById(R.id.display);
        themeLabel = findViewById(R.id.themeLabel);

        // Восстановление состояния дисплея
        if (savedInstanceState != null) {
            input = new StringBuilder(savedInstanceState.getString(KEY_DISPLAY, ""));
            display.setText(input.length() == 0 ? "0" : input.toString());
        }

        updateThemeLabel(); // Обновляем надпись темы при старте

        // Обработка чисел и точки
        int[] numberButtons = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3,
                R.id.btn4, R.id.btn5, R.id.btn6, R.id.btn7,
                R.id.btn8, R.id.btn9, R.id.btnDot
        };

        for (int id : numberButtons) {
            findViewById(id).setOnClickListener(v -> {
                Button b = (Button) v;
                input.append(b.getText().toString());
                display.setText(input.toString());
            });
        }

        // Обработка операций
        int[] opButtons = {
                R.id.btnPlus, R.id.btnMinus, R.id.btnMultiply, R.id.btnDivide
        };

        for (int id : opButtons) {
            findViewById(id).setOnClickListener(v -> {
                Button b = (Button) v;
                input.append(" ").append(b.getText().toString()).append(" ");
                display.setText(input.toString());
            });
        }

        // Очистка
        findViewById(R.id.btnClear).setOnClickListener(v -> {
            input.setLength(0);
            display.setText("0");
        });

        // Пока минимальный функционал для =
        findViewById(R.id.btnEquals).setOnClickListener(v -> display.setText(input.toString()));
    }

    private void updateThemeLabel() {
        boolean isDark = (getResources().getConfiguration().uiMode
                & Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES;
        themeLabel.setText(isDark ? R.string.theme_dark : R.string.theme_light);
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(KEY_DISPLAY, input.toString());
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        updateThemeLabel();
    }
}

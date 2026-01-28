package com.example.calculation_hub;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SimpleCalculatorActivity extends AppCompatActivity {

    private TextView tvDisplay;
    private String currentNumber = "";
    private String operator = "";
    private double result = 0;
    private boolean isDarkMode;
    private LinearLayout mainLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_simple_calculator);

        mainLayout = findViewById(R.id.main_layout);
        tvDisplay = findViewById(R.id.tvDisplay);

        Intent intent = getIntent();
        isDarkMode = intent.getBooleanExtra("isDarkMode", true); // Default to dark mode

        applyTheme();

        // Number Buttons
        findViewById(R.id.btnZero).setOnClickListener(v -> onNumberClick("0"));
        findViewById(R.id.btnOne).setOnClickListener(v -> onNumberClick("1"));
        findViewById(R.id.btnTwo).setOnClickListener(v -> onNumberClick("2"));
        findViewById(R.id.btnThree).setOnClickListener(v -> onNumberClick("3"));
        findViewById(R.id.btnFour).setOnClickListener(v -> onNumberClick("4"));
        findViewById(R.id.btnFive).setOnClickListener(v -> onNumberClick("5"));
        findViewById(R.id.btnSix).setOnClickListener(v -> onNumberClick("6"));
        findViewById(R.id.btnSeven).setOnClickListener(v -> onNumberClick("7"));
        findViewById(R.id.btnEight).setOnClickListener(v -> onNumberClick("8"));
        findViewById(R.id.btnNine).setOnClickListener(v -> onNumberClick("9"));

        // Operator Buttons
        findViewById(R.id.btnAdd).setOnClickListener(v -> onOperatorClick("+"));
        findViewById(R.id.btnSubtract).setOnClickListener(v -> onOperatorClick("-"));
        findViewById(R.id.btnMultiply).setOnClickListener(v -> onOperatorClick("*"));
        findViewById(R.id.btnDivide).setOnClickListener(v -> onOperatorClick("/"));

        // Equals and Clear Buttons
        findViewById(R.id.btnEquals).setOnClickListener(v -> onEqualsClick());
        findViewById(R.id.btnClear).setOnClickListener(v -> onClearClick());
    }

    private void onNumberClick(String number) {
        currentNumber += number;
        tvDisplay.setText(currentNumber);
    }

    private void onOperatorClick(String op) {
        if (!currentNumber.isEmpty()) {
            if (!operator.isEmpty()) {
                onEqualsClick();
            }
            result = Double.parseDouble(currentNumber);
            operator = op;
            currentNumber = "";
        }
    }

    private void onEqualsClick() {
        if (!operator.isEmpty() && !currentNumber.isEmpty()) {
            double secondNumber = Double.parseDouble(currentNumber);
            switch (operator) {
                case "+":
                    result += secondNumber;
                    break;
                case "-":
                    result -= secondNumber;
                    break;
                case "*":
                    result *= secondNumber;
                    break;
                case "/":
                    if (secondNumber != 0) {
                        result /= secondNumber;
                    } else {
                        tvDisplay.setText("Error");
                        return;
                    }
                    break;
            }
            tvDisplay.setText(String.valueOf(result));
            currentNumber = String.valueOf(result);
            operator = "";
        }
    }

    private void onClearClick() {
        currentNumber = "";
        operator = "";
        result = 0;
        tvDisplay.setText("0");
    }

    private void applyTheme() {
        if (isDarkMode) {
            // Dark Mode
            mainLayout.setBackgroundColor(Color.parseColor("#000000"));
            tvDisplay.setTextColor(Color.WHITE);
            tvDisplay.setBackgroundColor(Color.parseColor("#1A1A1A"));
        } else {
            // Light Mode
            mainLayout.setBackgroundColor(Color.parseColor("#FFFFFF"));
            tvDisplay.setTextColor(Color.BLACK);
            tvDisplay.setBackgroundColor(Color.parseColor("#F2F2F2"));
        }
    }
}

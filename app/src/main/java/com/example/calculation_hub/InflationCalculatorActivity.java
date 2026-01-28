package com.example.calculation_hub;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class InflationCalculatorActivity extends AppCompatActivity {

    private ScrollView mainLayout;
    private boolean isDarkMode;

    private EditText etCurrentAmount, etInflationRate, etDuration;
    private TextView tvFutureValue;
    private TextView tvCurrentAmountLabel, tvInflationRateLabel, tvDurationLabel, tvFutureValueLabel, tvEquivalentValueLabel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inflation_calculator);

        mainLayout = findViewById(R.id.inflation_calculator_main_layout);
        etCurrentAmount = findViewById(R.id.etCurrentAmount);
        etInflationRate = findViewById(R.id.etInflationRate);
        etDuration = findViewById(R.id.etDuration);
        tvFutureValue = findViewById(R.id.tvFutureValue);

        tvCurrentAmountLabel = findViewById(R.id.tvCurrentAmountLabel);
        tvInflationRateLabel = findViewById(R.id.tvInflationRateLabel);
        tvDurationLabel = findViewById(R.id.tvDurationLabel);
        tvFutureValueLabel = findViewById(R.id.tvFutureValueLabel);
        tvEquivalentValueLabel = findViewById(R.id.tvEquivalentValueLabel);

        Intent intent = getIntent();
        isDarkMode = intent.getBooleanExtra("isDarkMode", true);
        applyTheme();

        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateFutureValue();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };

        etCurrentAmount.addTextChangedListener(textWatcher);
        etInflationRate.addTextChangedListener(textWatcher);
        etDuration.addTextChangedListener(textWatcher);
    }

    private void calculateFutureValue() {
        String currentAmountStr = etCurrentAmount.getText().toString();
        String inflationRateStr = etInflationRate.getText().toString();
        String durationStr = etDuration.getText().toString();

        if (!currentAmountStr.isEmpty() && !inflationRateStr.isEmpty() && !durationStr.isEmpty()) {
            try {
                double currentAmount = Double.parseDouble(currentAmountStr);
                double inflationRate = Double.parseDouble(inflationRateStr) / 100;
                int duration = Integer.parseInt(durationStr);

                double futureValue = currentAmount * Math.pow(1 + inflationRate, duration);

                tvFutureValue.setText(String.format("%.2f", futureValue));

            } catch (NumberFormatException e) {
                tvFutureValue.setText("0.00");
            }
        } else {
            tvFutureValue.setText("0.00");
        }
    }

    private void applyTheme() {
        if (isDarkMode) {
            // Dark Mode
            mainLayout.setBackgroundColor(Color.parseColor("#000000"));
            tvCurrentAmountLabel.setTextColor(Color.WHITE);
            etCurrentAmount.setTextColor(Color.WHITE);
            tvInflationRateLabel.setTextColor(Color.WHITE);
            etInflationRate.setTextColor(Color.WHITE);
            tvDurationLabel.setTextColor(Color.WHITE);
            etDuration.setTextColor(Color.WHITE);
            tvFutureValueLabel.setTextColor(Color.WHITE);
            tvFutureValue.setTextColor(Color.WHITE);
            tvEquivalentValueLabel.setTextColor(Color.WHITE);
        } else {
            // Light Mode
            mainLayout.setBackgroundColor(Color.parseColor("#FFFFFF"));
            tvCurrentAmountLabel.setTextColor(Color.BLACK);
            etCurrentAmount.setTextColor(Color.BLACK);
            tvInflationRateLabel.setTextColor(Color.BLACK);
            etInflationRate.setTextColor(Color.BLACK);
            tvDurationLabel.setTextColor(Color.BLACK);
            etDuration.setTextColor(Color.BLACK);
            tvFutureValueLabel.setTextColor(Color.BLACK);
            tvFutureValue.setTextColor(Color.BLACK);
            tvEquivalentValueLabel.setTextColor(Color.BLACK);
        }
    }
}

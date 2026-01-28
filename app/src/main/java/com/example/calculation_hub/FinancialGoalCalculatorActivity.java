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

public class FinancialGoalCalculatorActivity extends AppCompatActivity {

    private ScrollView mainLayout;
    private boolean isDarkMode;

    private EditText etTargetAmount, etReturnRate, etTimePeriod;
    private TextView tvRequiredSip, tvTotalAmountInvested;
    private TextView tvTargetAmountLabel, tvReturnRateLabel, tvTimePeriodLabel, tvRequiredSipLabel, tvTotalAmountInvestedLabel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_financial_goal_calculator);

        mainLayout = findViewById(R.id.financial_goal_main_layout);
        etTargetAmount = findViewById(R.id.etTargetAmount);
        etReturnRate = findViewById(R.id.etReturnRate);
        etTimePeriod = findViewById(R.id.etTimePeriod);
        tvRequiredSip = findViewById(R.id.tvRequiredSip);
        tvTotalAmountInvested = findViewById(R.id.tvTotalAmountInvested);

        tvTargetAmountLabel = findViewById(R.id.tvTargetAmountLabel);
        tvReturnRateLabel = findViewById(R.id.tvReturnRateLabel);
        tvTimePeriodLabel = findViewById(R.id.tvTimePeriodLabel);
        tvRequiredSipLabel = findViewById(R.id.tvRequiredSipLabel);
        tvTotalAmountInvestedLabel = findViewById(R.id.tvTotalAmountInvestedLabel);

        Intent intent = getIntent();
        isDarkMode = intent.getBooleanExtra("isDarkMode", true);
        applyTheme();

        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateSip();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };

        etTargetAmount.addTextChangedListener(textWatcher);
        etReturnRate.addTextChangedListener(textWatcher);
        etTimePeriod.addTextChangedListener(textWatcher);
    }

    private void calculateSip() {
        String targetAmountStr = etTargetAmount.getText().toString();
        String returnRateStr = etReturnRate.getText().toString();
        String timePeriodStr = etTimePeriod.getText().toString();

        if (!targetAmountStr.isEmpty() && !returnRateStr.isEmpty() && !timePeriodStr.isEmpty()) {
            try {
                double targetAmount = Double.parseDouble(targetAmountStr);
                double annualRate = Double.parseDouble(returnRateStr) / 100;
                double monthlyRate = annualRate / 12;
                int years = Integer.parseInt(timePeriodStr);
                int months = years * 12;

                if (months > 0 && monthlyRate > 0) {
                    double futureValueFactor = Math.pow(1 + monthlyRate, months);
                    double requiredSip = (targetAmount * monthlyRate) / (futureValueFactor - 1);
                    double totalInvested = requiredSip * months;

                    tvRequiredSip.setText(String.format("%.2f", requiredSip));
                    tvTotalAmountInvested.setText(String.format("%.2f", totalInvested));
                } else {
                    clearResults();
                }

            } catch (NumberFormatException e) {
                clearResults();
            }
        } else {
            clearResults();
        }
    }

    private void clearResults() {
        tvRequiredSip.setText("0.00");
        tvTotalAmountInvested.setText("0.00");
    }

    private void applyTheme() {
        if (isDarkMode) {
            // Dark Mode
            mainLayout.setBackgroundColor(Color.parseColor("#000000"));
            tvTargetAmountLabel.setTextColor(Color.WHITE);
            etTargetAmount.setTextColor(Color.WHITE);
            tvReturnRateLabel.setTextColor(Color.WHITE);
            etReturnRate.setTextColor(Color.WHITE);
            tvTimePeriodLabel.setTextColor(Color.WHITE);
            etTimePeriod.setTextColor(Color.WHITE);
            tvRequiredSipLabel.setTextColor(Color.WHITE);
            tvRequiredSip.setTextColor(Color.WHITE);
            tvTotalAmountInvestedLabel.setTextColor(Color.WHITE);
            tvTotalAmountInvested.setTextColor(Color.WHITE);
        } else {
            // Light Mode
            mainLayout.setBackgroundColor(Color.parseColor("#FFFFFF"));
            tvTargetAmountLabel.setTextColor(Color.BLACK);
            etTargetAmount.setTextColor(Color.BLACK);
            tvReturnRateLabel.setTextColor(Color.BLACK);
            etReturnRate.setTextColor(Color.BLACK);
            tvTimePeriodLabel.setTextColor(Color.BLACK);
            etTimePeriod.setTextColor(Color.BLACK);
            tvRequiredSipLabel.setTextColor(Color.BLACK);
            tvRequiredSip.setTextColor(Color.BLACK);
            tvTotalAmountInvestedLabel.setTextColor(Color.BLACK);
            tvTotalAmountInvested.setTextColor(Color.BLACK);
        }
    }
}

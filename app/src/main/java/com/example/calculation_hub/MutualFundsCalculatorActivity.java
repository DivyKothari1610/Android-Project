package com.example.calculation_hub;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MutualFundsCalculatorActivity extends AppCompatActivity {

    private ScrollView mainLayout;
    private boolean isDarkMode;

    private EditText etLumpsumAmount, etExpectedReturnRate, etTimePeriod;
    private TextView tvTotalAmountInvested, tvEstReturns, tvTotalValue;
    private TextView tvLumpsumAmountLabel, tvExpectedReturnRateLabel, tvTimePeriodLabel, tvTotalAmountInvestedLabel, tvEstReturnsLabel, tvTotalValueLabel;
    private Button btnCalculate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mutual_funds_calculator);

        mainLayout = findViewById(R.id.mutual_funds_calculator_main_layout);
        etLumpsumAmount = findViewById(R.id.etLumpsumAmount);
        etExpectedReturnRate = findViewById(R.id.etExpectedReturnRate);
        etTimePeriod = findViewById(R.id.etTimePeriod);
        tvTotalAmountInvested = findViewById(R.id.tvTotalAmountInvested);
        tvEstReturns = findViewById(R.id.tvEstReturns);
        tvTotalValue = findViewById(R.id.tvTotalValue);
        btnCalculate = findViewById(R.id.btnCalculate);

        tvLumpsumAmountLabel = findViewById(R.id.tvLumpsumAmountLabel);
        tvExpectedReturnRateLabel = findViewById(R.id.tvExpectedReturnRateLabel);
        tvTimePeriodLabel = findViewById(R.id.tvTimePeriodLabel);
        tvTotalAmountInvestedLabel = findViewById(R.id.tvTotalAmountInvestedLabel);
        tvEstReturnsLabel = findViewById(R.id.tvEstReturnsLabel);
        tvTotalValueLabel = findViewById(R.id.tvTotalValueLabel);

        Intent intent = getIntent();
        isDarkMode = intent.getBooleanExtra("isDarkMode", true);
        applyTheme();

        btnCalculate.setOnClickListener(v -> calculateMutualFunds());
    }

    private void calculateMutualFunds() {
        String lumpsumAmountStr = etLumpsumAmount.getText().toString();
        String expectedReturnRateStr = etExpectedReturnRate.getText().toString();
        String timePeriodStr = etTimePeriod.getText().toString();

        if (!lumpsumAmountStr.isEmpty() && !expectedReturnRateStr.isEmpty() && !timePeriodStr.isEmpty()) {
            try {
                double p = Double.parseDouble(lumpsumAmountStr);
                double r = Double.parseDouble(expectedReturnRateStr) / 100;
                int t = Integer.parseInt(timePeriodStr);

                double totalValue = p * Math.pow(1 + r, t);
                double estReturns = totalValue - p;

                tvTotalAmountInvested.setText(String.format("₹ %.2f", p));
                tvEstReturns.setText(String.format("₹ %.2f", estReturns));
                tvTotalValue.setText(String.format("₹ %.2f", totalValue));

            } catch (NumberFormatException e) {
                clearResults();
            }
        } else {
            clearResults();
        }
    }

    private void clearResults() {
        tvTotalAmountInvested.setText("₹ 0.00");
        tvEstReturns.setText("₹ 0.00");
        tvTotalValue.setText("₹ 0.00");
    }

    private void applyTheme() {
        if (isDarkMode) {
            // Dark Mode
            mainLayout.setBackgroundColor(Color.parseColor("#000000"));
            tvLumpsumAmountLabel.setTextColor(Color.WHITE);
            etLumpsumAmount.setTextColor(Color.WHITE);
            tvExpectedReturnRateLabel.setTextColor(Color.WHITE);
            etExpectedReturnRate.setTextColor(Color.WHITE);
            tvTimePeriodLabel.setTextColor(Color.WHITE);
            etTimePeriod.setTextColor(Color.WHITE);
            tvTotalAmountInvestedLabel.setTextColor(Color.WHITE);
            tvTotalAmountInvested.setTextColor(Color.WHITE);
            tvEstReturnsLabel.setTextColor(Color.WHITE);
            tvEstReturns.setTextColor(Color.WHITE);
            tvTotalValueLabel.setTextColor(Color.WHITE);
            tvTotalValue.setTextColor(Color.WHITE);
        } else {
            // Light Mode
            mainLayout.setBackgroundColor(Color.parseColor("#FFFFFF"));
            tvLumpsumAmountLabel.setTextColor(Color.BLACK);
            etLumpsumAmount.setTextColor(Color.BLACK);
            tvExpectedReturnRateLabel.setTextColor(Color.BLACK);
            etExpectedReturnRate.setTextColor(Color.BLACK);
            tvTimePeriodLabel.setTextColor(Color.BLACK);
            etTimePeriod.setTextColor(Color.BLACK);
            tvTotalAmountInvestedLabel.setTextColor(Color.BLACK);
            tvTotalAmountInvested.setTextColor(Color.BLACK);
            tvEstReturnsLabel.setTextColor(Color.BLACK);
            tvEstReturns.setTextColor(Color.BLACK);
            tvTotalValueLabel.setTextColor(Color.BLACK);
            tvTotalValue.setTextColor(Color.BLACK);
        }
    }
}

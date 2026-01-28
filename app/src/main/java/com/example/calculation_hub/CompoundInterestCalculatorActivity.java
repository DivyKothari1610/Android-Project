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

public class CompoundInterestCalculatorActivity extends AppCompatActivity {

    private ScrollView mainLayout;
    private boolean isDarkMode;

    private EditText etPrincipal, etInterestRate, etTimePeriod;
    private TextView tvInterestEarned, tvTotalAmount;
    private TextView tvPrincipalLabel, tvInterestRateLabel, tvTimePeriodLabel, tvInterestEarnedLabel, tvTotalAmountLabel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_compound_interest_calculator);

        mainLayout = findViewById(R.id.compound_interest_main_layout);
        etPrincipal = findViewById(R.id.etPrincipal);
        etInterestRate = findViewById(R.id.etInterestRate);
        etTimePeriod = findViewById(R.id.etTimePeriod);
        tvInterestEarned = findViewById(R.id.tvInterestEarned);
        tvTotalAmount = findViewById(R.id.tvTotalAmount);

        tvPrincipalLabel = findViewById(R.id.tvPrincipalLabel);
        tvInterestRateLabel = findViewById(R.id.tvInterestRateLabel);
        tvTimePeriodLabel = findViewById(R.id.tvTimePeriodLabel);
        tvInterestEarnedLabel = findViewById(R.id.tvInterestEarnedLabel);
        tvTotalAmountLabel = findViewById(R.id.tvTotalAmountLabel);

        Intent intent = getIntent();
        isDarkMode = intent.getBooleanExtra("isDarkMode", true);
        applyTheme();

        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateCompoundInterest();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };

        etPrincipal.addTextChangedListener(textWatcher);
        etInterestRate.addTextChangedListener(textWatcher);
        etTimePeriod.addTextChangedListener(textWatcher);
    }

    private void calculateCompoundInterest() {
        String principalStr = etPrincipal.getText().toString();
        String rateStr = etInterestRate.getText().toString();
        String timeStr = etTimePeriod.getText().toString();

        if (!principalStr.isEmpty() && !rateStr.isEmpty() && !timeStr.isEmpty()) {
            try {
                double principal = Double.parseDouble(principalStr);
                double rate = Double.parseDouble(rateStr) / 100;
                double time = Double.parseDouble(timeStr);

                double totalAmount = principal * Math.pow(1 + rate, time);
                double interest = totalAmount - principal;

                tvInterestEarned.setText(String.format("%.2f", interest));
                tvTotalAmount.setText(String.format("%.2f", totalAmount));

            } catch (NumberFormatException e) {
                tvInterestEarned.setText("0.00");
                tvTotalAmount.setText("0.00");
            }
        }
    }

    private void applyTheme() {
        if (isDarkMode) {
            // Dark Mode
            mainLayout.setBackgroundColor(Color.parseColor("#000000"));
            tvPrincipalLabel.setTextColor(Color.WHITE);
            etPrincipal.setTextColor(Color.WHITE);
            tvInterestRateLabel.setTextColor(Color.WHITE);
            etInterestRate.setTextColor(Color.WHITE);
            tvTimePeriodLabel.setTextColor(Color.WHITE);
            etTimePeriod.setTextColor(Color.WHITE);
            tvInterestEarnedLabel.setTextColor(Color.WHITE);
            tvInterestEarned.setTextColor(Color.WHITE);
            tvTotalAmountLabel.setTextColor(Color.WHITE);
            tvTotalAmount.setTextColor(Color.WHITE);
        } else {
            // Light Mode
            mainLayout.setBackgroundColor(Color.parseColor("#FFFFFF"));
            tvPrincipalLabel.setTextColor(Color.BLACK);
            etPrincipal.setTextColor(Color.BLACK);
            tvInterestRateLabel.setTextColor(Color.BLACK);
            etInterestRate.setTextColor(Color.BLACK);
            tvTimePeriodLabel.setTextColor(Color.BLACK);
            etTimePeriod.setTextColor(Color.BLACK);
            tvInterestEarnedLabel.setTextColor(Color.BLACK);
            tvInterestEarned.setTextColor(Color.BLACK);
            tvTotalAmountLabel.setTextColor(Color.BLACK);
            tvTotalAmount.setTextColor(Color.BLACK);
        }
    }
}
